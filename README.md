# Net247 · Wi-Fi & Network Tools

Net247 là ứng dụng tiện ích mạng độc lập, gồm giao diện web và ứng dụng Android native.

## Bản web
- GitHub Pages: https://vodanhhp.github.io/Net247/
- Máy tính subnet IPv4 và kiểm tra truy cập HTTPS.
- Trình duyệt không có quyền quét toàn bộ LAN hoặc đọc đầy đủ thông tin Wi-Fi hệ thống.

## Android native
- Mã nguồn Android nằm trong thư mục `app/`.
- Package: `com.net247.tools`.
- Bản nền tảng đầu tiên đọc trạng thái Wi-Fi, SSID/BSSID (nếu Android cho phép), RSSI, tần số, tốc độ liên kết, IPv4, gateway và DNS.
- Android 12 có thể yêu cầu quyền vị trí và bật dịch vụ vị trí để cung cấp SSID/BSSID.
- APK debug được build tự động bằng GitHub Actions. Mở tab Actions, chọn workflow **Build Net247 Android APK**, tải artifact `Net247-debug-apk`.

## Build tại máy
Cài Android SDK và Gradle 8.9, sau đó chạy `gradle assembleDebug`.
APK đầu ra: `app/build/outputs/apk/debug/app-debug.apk`.

## Lộ trình
1. Hoàn thiện và kiểm thử thông tin Wi-Fi trên điện thoại Android thật.
2. Quét thiết bị trong LAN được người dùng quản lý; chỉ hiển thị thông tin mà hệ điều hành và mạng cho phép.
3. Chẩn đoán kết nối và kiểm tra dịch vụ có kiểm soát.
4. Lịch sử quét và xuất báo cáo.

**An toàn:** Net247 chỉ hỗ trợ phân tích kết nối và thiết bị trong mạng mà người dùng sở hữu hoặc được ủy quyền. Ứng dụng không dò, lấy hoặc bẻ khóa mật khẩu Wi-Fi.
