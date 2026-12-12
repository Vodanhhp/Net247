# Nhật ký phát triển Net247

## Phiên làm việc: 12/12/2026

### Mục tiêu đang thực hiện
- Xây dựng Net247 thành ứng dụng tiện ích Wi-Fi/mạng độc lập.
- Ưu tiên bản web để kiểm tra chức năng; chỉ chuyển sang APK Android khi bản web và thiết kế đã ổn định.
- Không xây dựng tính năng dò mật khẩu, bẻ khóa hoặc vượt xác thực modem. Tập trung vào quản lý mạng hợp pháp và khôi phục quyền truy cập thiết bị do người dùng sở hữu/quản lý.

### Trạng thái chức năng
- Đã có công cụ subnet IPv4, lập kế hoạch DHCP, tra cứu DNS, kiểm tra truy cập HTTPS/độ trễ, phân tích IPv4/MAC/URL, tra cứu cổng.
- Có sổ thiết bị LAN nhập thủ công; đây không phải chức năng quét thiết bị tự động.
- Có hồ sơ cấu hình mạng lưu trong trình duyệt.
- Có mục mở trang quản trị modem theo địa chỉ IP, giao thức và cổng; chưa tự phát hiện Gateway, chưa tự đăng nhập.
- Trình duyệt web không thể quét trực tiếp các SSID xung quanh hoặc đọc đầy đủ RSSI/kênh/băng tần. Cần tích hợp Android Wi-Fi API ở giai đoạn APK.

### Cập nhật mới nhất
- Đã bổ sung trong mục Công cụ mạng phần **Khôi phục quyền truy cập modem**:
  1. Kiểm tra tem/thông tin bàn giao của modem.
  2. Dùng ứng dụng hoặc cổng khách hàng của nhà mạng.
  3. Liên hệ nhà mạng để cấp lại thông tin quản trị.
  4. Chỉ reset về mặc định khi có quyền quản lý và đã hiểu cấu hình có thể bị xóa (PPPoE, VLAN, Wi-Fi, bridge...).
- Đã giữ lại chức năng mở trang quản trị modem hiện tại.
- Không có chức năng bỏ qua đăng nhập hay dò mật khẩu.

### GitHub / triển khai
- Repo: https://github.com/Vodanhhp/Net247
- Ứng dụng: https://vodanhhp.github.io/Net247/
- Commit cập nhật khôi phục modem: `9a783c04f013483b77022ab2feb09aed737dd7b8`
- GitHub Actions run: https://github.com/Vodanhhp/Net247/actions/runs/48973190461
- Trạng thái lần kiểm tra gần nhất: đang chờ triển khai; cần kiểm tra lại Actions trước khi xác nhận bản web đã cập nhật.
- Lần triển khai trước đó thành công: commit `d84954129fedc2908ecadfe3568250c710254f8b`, run `48972701007`.

### Việc cần làm khi tiếp tục
1. Kiểm tra trạng thái Actions run `48973190461`; nếu thất bại thì xem log và sửa.
2. Kiểm tra mục Truy cập & quản lý modem và phần Khôi phục quyền truy cập trên bản web sau triển khai.
3. Tiếp tục rà soát từng nút/chức năng của Net247 để đảm bảo hoạt động thực tế, không chỉ có giao diện.
4. Hoàn thiện mục Quét Wi-Fi: thiết kế và mô tả rõ giới hạn ở bản web; khi làm APK mới tích hợp quét Wi-Fi thật (SSID, RSSI, kênh, băng tần, bảo mật tùy quyền hệ điều hành).
5. Chưa tạo APK ở giai đoạn này; tiếp tục hoàn thiện và kiểm tra trên web trước.

### Lưu ý an toàn và phạm vi
- Chỉ hướng dẫn quản lý modem/mạng mà người dùng sở hữu hoặc được phép quản lý.
- Không sửa hoặc tác động đến dự án BAOTRI Mini.
