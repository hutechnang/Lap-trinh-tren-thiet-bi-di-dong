# 🔧 Các Công Nghệ Được Sử Dụng Trong Dự Án

## 📱 Framework & Ngôn Ngữ

### 1. **Flutter**
- **Phiên bản SDK**: ^3.9.2
- **Mô tả**: Framework chính để phát triển ứng dụng đa nền tảng
- **Nền tảng hỗ trợ**:
  - Android
  - iOS
  - Web
  - Windows
  - Linux
  - macOS

---

## 🔥 Firebase Services (Backend & Cloud)

### 2. **Firebase Core** (`firebase_core: ^3.8.0`)
- Khởi tạo và cấu hình Firebase cho ứng dụng

### 3. **Firebase Authentication** (`firebase_auth: ^5.3.3`)
- Xác thực người dùng
- Hỗ trợ:
  - Email/Password
  - Google Sign-In
  - Anonymous authentication

### 4. **Cloud Firestore** (`cloud_firestore: ^5.5.1`)
- Cơ sở dữ liệu NoSQL real-time
- Lưu trữ dữ liệu thú cưng, lịch hẹn, chat
- Đồng bộ real-time

### 5. **Firebase Realtime Database** (`firebase_database: ^11.3.5`)
- Cơ sở dữ liệu real-time bổ sung
- Đồng bộ dữ liệu theo thời gian thực

### 6. **Firebase Storage** (`firebase_storage: ^12.3.4`)
- Lưu trữ file (ảnh, video)
- Upload/download media

### 7. **Firebase Cloud Messaging** (`firebase_messaging: ^15.1.3`)
- Push notifications
- Thông báo đa nền tảng
- Background message handling

---

## 🎨 State Management & UI

### 8. **Provider** (`provider: ^6.0.5`)
- Quản lý state của ứng dụng
- State management pattern
- Dependency injection

### 9. **Flutter Localizations** (`flutter_localizations`)
- Hỗ trợ đa ngôn ngữ tích hợp Flutter

---

## 📊 UI Components & Libraries

### 10. **fl_chart** (`fl_chart: ^0.68.0`)
- Vẽ biểu đồ (line chart, pie chart, bar chart)
- Thống kê và visualization

### 11. **table_calendar** (`table_calendar: ^3.0.9`)
- Hiển thị lịch
- Quản lý lịch hẹn
- Calendar widget

### 12. **timeline_tile** (`timeline_tile: ^2.0.0`)
- Timeline view cho nhật ký chăm sóc
- Hiển thị timeline

### 13. **flutter_animate** (`flutter_animate: ^4.5.0`)
- Animation cho UI
- Hiệu ứng chuyển động
- Loading animations

---

## 🗣️ Đa Ngôn Ngữ

### 14. **easy_localization** (`easy_localization: ^3.0.7`)
- Quản lý đa ngôn ngữ
- Hỗ trợ: Tiếng Việt, Tiếng Anh
- Dễ dàng mở rộng thêm ngôn ngữ

### 15. **intl** (`intl: ^0.20.2`)
- Formatting ngày tháng, số, tiền tệ
- Internationalization utilities

---

## 📸 Media & Camera

### 16. **image_picker** (`image_picker: ^1.0.0`)
- Chọn ảnh từ gallery
- Chụp ảnh từ camera
- Upload ảnh thú cưng

### 17. **video_player** (`video_player: ^2.8.2`)
- Phát video
- Video playback

### 18. **video_thumbnail** (`video_thumbnail: ^0.5.3`)
- Tạo thumbnail từ video
- Preview video

---

## 🎵 Audio & Sound

### 19. **just_audio** (`just_audio: ^0.9.36`)
- Phát nhạc nền
- Audio player với controls

### 20. **audioplayers** (`audioplayers: ^5.2.1`)
- Phát âm thanh
- Sound effects
- Background music

### 21. **audio_session** (`audio_session: ^0.1.18`)
- Quản lý audio session
- Xử lý audio focus
- Tích hợp với hệ thống audio

---

## 🗣️ Speech Recognition

### 22. **speech_to_text** (`speech_to_text: ^7.0.0`)
- Nhận diện giọng nói
- Chuyển đổi speech to text
- Hỗ trợ tiếng Việt

---

## 🔐 Authentication & Social Login

### 23. **google_sign_in** (`google_sign_in: ^6.2.1`)
- Đăng nhập bằng Google
- OAuth authentication
- Social authentication

---

## 📱 Local Storage & Preferences

### 24. **shared_preferences** (`shared_preferences: ^2.3.3`)
- Lưu trữ cài đặt local
- Lưu theme preference
- Lưu locale settings
- Lưu music preference

### 25. **path_provider** (`path_provider: ^2.1.2`)
- Truy cập đường dẫn file system
- Lưu file local
- Path management

---

## 📄 Export & Share

### 26. **pdf** (`pdf: ^3.10.7`)
- Tạo file PDF
- Export dữ liệu ra PDF
- Generate PDF reports

### 27. **share_plus** (`share_plus: ^7.2.2`)
- Chia sẻ nội dung
- Share qua email, SMS, social media
- Native sharing

---

## 🔔 Notifications

### 28. **flutter_local_notifications** (`flutter_local_notifications: ^17.0.0`)
- Local notifications
- Nhắc lịch hẹn
- Reminder notifications

### 29. **timezone** (`timezone: ^0.9.4`)
- Quản lý timezone
- Xử lý thời gian đa múi giờ
- Timezone conversions

---

## 🔒 Permissions

### 30. **permission_handler** (`permission_handler: ^11.2.0`)
- Yêu cầu quyền truy cập
- Camera permission
- Storage permission
- Microphone permission

---

## 🏗️ Architecture & Patterns

### State Management Pattern
- **Provider** - State management
- **Service Layer** - Business logic
- **Repository Pattern** - Data access

### Code Organization
- **Screen Layer** - UI screens
- **Service Layer** - Business services
- **Model Layer** - Data models

---

## 📦 Development Tools

### 31. **flutter_lints** (`flutter_lints: ^5.0.0`)
- Linting rules
- Code quality
- Static analysis

### 32. **flutter_test**
- Unit testing
- Widget testing
- Integration testing

---

## 🌐 Platform-Specific

### Android
- **Gradle** - Build system
- **Kotlin/Java** - Native code
- **Google Services** - Firebase integration

### iOS
- **Xcode** - Development environment
- **Swift/Objective-C** - Native code
- **CocoaPods** - Dependency management

### Web
- **HTML/CSS/JS** - Web compilation target
- **Canvas API** - Rendering

---

## 📊 Tổng Kết

### Số lượng Packages: **40+ dependencies**

### Phân loại:
1. **Firebase Services**: 6 packages
2. **UI Components**: 5 packages
3. **Media & Audio**: 6 packages
4. **Storage & Preferences**: 2 packages
5. **Authentication**: 2 packages
6. **Localization**: 2 packages
7. **Export & Share**: 2 packages
8. **Notifications**: 2 packages
9. **Utilities**: 5+ packages
10. **Development**: 2 packages

### Công nghệ chính:
- ✅ **Flutter** - Framework chính
- ✅ **Firebase** - Backend & Cloud Services
- ✅ **Provider** - State Management
- ✅ **Material Design** - UI Design System

---

## 🎯 Ưu điểm của Tech Stack

1. **Đa nền tảng**: Một codebase cho tất cả platforms
2. **Real-time**: Firebase Firestore cho real-time sync
3. **Scalable**: Firebase backend có thể scale tự động
4. **Modern UI**: Flutter Material Design
5. **Rich Features**: 40+ packages hỗ trợ đầy đủ tính năng
6. **Developer Experience**: Hot reload, fast development
7. **Community**: Hỗ trợ cộng đồng lớn
8. **Performance**: Native performance trên mọi platform

---

## 📚 Tài Liệu Tham Khảo

- [Flutter Documentation](https://flutter.dev/docs)
- [Firebase Documentation](https://firebase.google.com/docs)
- [Provider Package](https://pub.dev/packages/provider)
- [Firebase for Flutter](https://firebase.flutter.dev/)

---

*Tài liệu này được tạo tự động từ phân tích `pubspec.yaml` và codebase.*

