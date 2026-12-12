# Net247 · Network Tools

Ứng dụng web hướng Android-first dành cho chẩn đoán và quản lý mạng LAN/Wi-Fi.

## Chạy thử
- Repository này dùng GitHub Pages.
- Vào **Settings → Pages** và chọn **Source: GitHub Actions** (chỉ cần thiết lập lần đầu).
- Workflow `.github/workflows/pages.yml` sẽ tự triển khai mỗi khi cập nhật nhánh `main`.
- Địa chỉ dự kiến: https://vodanhhp.github.io/Net247/ (chờ lần deploy đầu tiên hoàn tất).

## Hiện có
- Giao diện dashboard responsive, tối ưu màn hình điện thoại.
- Máy tính IPv4 subnet: network, broadcast, subnet mask và số host.
- Hiển thị trạng thái online/offline của trình duyệt.
- Thử gửi yêu cầu HTTP tới địa chỉ công khai (không phải ping ICMP).

## Giới hạn quan trọng
Bản GitHub Pages là ứng dụng web chạy trong trình duyệt. Trình duyệt không cấp quyền để ứng dụng tự do quét toàn bộ mạng LAN, đọc mật khẩu Wi-Fi, hoặc lấy đầy đủ SSID/BSSID/MAC/kênh Wi-Fi. Các tính năng đó cần phần Android native, quyền hệ thống tương ứng và kiểm thử trên thiết bị thật.

## Lộ trình
1. Android native: thông tin Wi-Fi, gateway, IP và cường độ tín hiệu.
2. Quét thiết bị LAN trong mạng được người dùng quản lý; hiển thị IP/hostname/MAC khi hệ điều hành và mạng cho phép.
3. Chẩn đoán kết nối và kiểm tra dịch vụ có kiểm soát.
4. Lịch sử quét và xuất báo cáo.

**An toàn:** Chỉ quét hoặc kiểm tra mạng và thiết bị bạn sở hữu hoặc được chủ sở hữu ủy quyền. Net247 không cung cấp chức năng lấy mật khẩu Wi-Fi của người khác.
