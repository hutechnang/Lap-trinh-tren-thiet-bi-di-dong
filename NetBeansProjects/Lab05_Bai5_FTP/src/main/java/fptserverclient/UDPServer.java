package fptserverclient;

import java.io.*;
import java.net.*;
import java.sql.*;
import java.util.*;
/**
 *
 * @author 2280602045_Đinh Ngọc Năng
 */
public class UDPServer {
    static final int PORT = 9876;

    // 1. Kết nối MySQL (XAMPP)
  public static Connection getConnection() {
    Connection conn = null;
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        // Đổi từ FTP_DB thành db_bai05 theo đúng thực tế của bạn
        String url = "jdbc:mysql://localhost:3306/db_bai05"; 
        String user = "root";
        String pass = ""; 
        conn = DriverManager.getConnection(url, user, pass);
    } catch (Exception e) {
        System.out.println("Lỗi kết nối CSDL: " + e.getMessage());
    }
    return conn;
}

    public void start() {
        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("Server FTP đang chạy tại port " + PORT + "...");
            
            // Tạo thư mục chứa file của Server nếu chưa có
            new File("ServerFiles").mkdirs();

            while (true) {
                // Chuẩn bị gói tin nhận
                byte[] buffer = new byte[2048]; // Tăng buffer lên chút để nhận lệnh dài
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet); // Chờ nhận dữ liệu

                // Tạo luồng xử lý riêng cho client này
                new Thread(new ClientHandler(socket, packet)).start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new UDPServer().start();
    }
}

// === CLASS XỬ LÝ RIÊNG BIỆT (MULTITHREAD) ===
class ClientHandler implements Runnable {
    private DatagramSocket socket;
    private DatagramPacket packet;
    
    // Thư mục lưu trữ file trên Server
    private static final String SERVER_FOLDER = "ServerFiles"; 

    public ClientHandler(DatagramSocket socket, DatagramPacket packet) {
        this.socket = socket;
        this.packet = packet;
    }

    @Override
    public void run() {
        try {
            // Lấy dữ liệu lệnh
            String request = new String(packet.getData(), 0, packet.getLength()).trim();
            InetAddress clientIP = packet.getAddress();
            int clientPort = packet.getPort();

            System.out.println("Nhận lệnh: " + request + " từ " + clientIP);

            // Phân tích lệnh: "COMMAND|param1|param2"
            String[] parts = request.split("\\|");
            String command = parts[0];

            // --- XỬ LÝ CÁC LOẠI LỆNH ---

            // 1. ĐĂNG NHẬP
            if (command.equals("LOGIN")) {
                String response = "FAIL_LOGIN";
                if (checkLogin(parts[1], parts[2])) response = "OK_LOGIN";
                send(response, clientIP, clientPort);
            } 
            // 2. ĐĂNG KÝ
            else if (command.equals("REGISTER")) {
                String response = "FAIL_REG";
                if (parts.length >= 5) { 
                    if (register(parts[1], parts[2], parts[3], parts[4])) response = "OK_REG";
                }
                send(response, clientIP, clientPort);
            }
            // 3. LẤY DANH SÁCH FILE (Mới thêm)
            else if (command.equals("LIST_FILES")) {
                File dir = new File(SERVER_FOLDER);
                String[] files = dir.list();
                // Gửi về danh sách file cách nhau bởi dấu phẩy
                String response = (files != null) ? String.join(",", files) : "";
                send(response, clientIP, clientPort);
            }
            // 4. UPLOAD FILE TỪ CLIENT (Mới thêm)
            else if (command.equals("UPLOAD")) {
                // Lệnh: UPLOAD|tenfile|dungluong
                String fileName = parts[1];
                long fileSize = Long.parseLong(parts[2]);
                
                // Báo Client là Server đã sẵn sàng nhận
                send("READY", clientIP, clientPort);
                
                // Bắt đầu nhận file
                File f = new File(SERVER_FOLDER + "/" + fileName);
                try (FileOutputStream fos = new FileOutputStream(f)) {
                    byte[] buffer = new byte[1024];
                    DatagramPacket filePacket = new DatagramPacket(buffer, buffer.length);
                    long totalReceived = 0;
                    
                    while (totalReceived < fileSize) {
                        socket.receive(filePacket);
                        // Chỉ nhận gói tin từ đúng client đang gửi
                        if (!filePacket.getAddress().equals(clientIP)) continue;
                        
                        fos.write(filePacket.getData(), 0, filePacket.getLength());
                        totalReceived += filePacket.getLength();
                    }
                }
                System.out.println("Đã nhận xong file: " + fileName);
            }
            // 5. DOWNLOAD FILE VỀ CLIENT (Mới thêm)
            else if (command.equals("DOWNLOAD")) {
                // Lệnh: DOWNLOAD|tenfile
                String fileName = parts[1];
                File f = new File(SERVER_FOLDER + "/" + fileName);
                
                if (f.exists()) {
                    // Gửi kích thước file trước: SIZE|12345
                    send("SIZE|" + f.length(), clientIP, clientPort);
                    
                    // Gửi dữ liệu file
                    try (FileInputStream fis = new FileInputStream(f)) {
                        byte[] buffer = new byte[1024];
                        int count;
                        while ((count = fis.read(buffer)) != -1) {
                            DatagramPacket dataPkt = new DatagramPacket(buffer, count, clientIP, clientPort);
                            socket.send(dataPkt);
                            // Ngủ 2ms để Client kịp nhận (Tránh UDP packet loss)
                            Thread.sleep(2); 
                        }
                    }
                } else {
                    send("ERROR_NO_FILE", clientIP, clientPort);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // Hàm gửi tin nhắn văn bản đơn giản
    private void send(String msg, InetAddress ip, int port) throws IOException {
        byte[] data = msg.getBytes();
        DatagramPacket pkt = new DatagramPacket(data, data.length, ip, port);
        socket.send(pkt);
    }

    // Hàm kiểm tra đăng nhập (Giữ nguyên của bạn)
    private boolean checkLogin(String u, String p) {
        try (Connection conn = UDPServer.getConnection()) {
            String sql = "SELECT * FROM Users WHERE Username=? AND Password=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, u);
            ps.setString(2, p);
            return ps.executeQuery().next();
        } catch (Exception e) { return false; }
    }

    // Hàm đăng ký (Giữ nguyên của bạn)
    // Sửa lại đoạn code bôi xanh trong ảnh image_381de8.png
public boolean register(String u, String p, String quyen, String duongdan) {
    try (Connection conn = UDPServer.getConnection()) {
        // Kiểm tra user tồn tại (cột là 'username' viết thường)
        String check = "SELECT * FROM users WHERE username=?"; 
        PreparedStatement psCheck = conn.prepareStatement(check);
        psCheck.setString(1, u);
        if(psCheck.executeQuery().next()) return false;

        // Lệnh INSERT (Sửa 'Permission' thành 'role', 'Username' thành 'username'...)
        String sql = "INSERT INTO users(username, password, role, path) VALUES(?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, u);
        ps.setString(2, p);
        ps.setString(3, quyen);
        ps.setString(4, duongdan);
        
        return ps.executeUpdate() > 0;
    } catch (Exception e) { 
        e.printStackTrace();
        return false; 
    }
}
}