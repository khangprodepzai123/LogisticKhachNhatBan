# Báo cáo thực tập tuần 1

## Thông tin chung

| Hạng mục | Nội dung |
| :--- | :--- |
| **Tên sinh viên** | Nguyễn Quốc Gia Khang |
| **Mã học viên** | `KhangNQG` |
| **Dự án** | Website Logistics cho khách hàng Nhật Bản (**株式会社いちご物流 / ICHIGO LOGISTICS Co., Ltd.**) |
| **Module** | Theo dõi đơn hàng (Shipment / Journey Tracking) |
| **Công cụ** | Google Antigravity |
| **Công nghệ** | Java 17, Spring Boot 3.4.2, Thymeleaf, Maven 3.9.9, HTML5 / CSS3 |
| **GitHub** | [https://github.com/khangprodepzai123/LogisticKhachNhatBan](https://github.com/khangprodepzai123/LogisticKhachNhatBan) |

---

## 1. Giới thiệu sơ về dự án

Dự án xây dựng website cho một doanh nghiệp logistics tại Nhật Bản mang tên **株式会社いちご物流 (ICHIGO LOGISTICS Co., Ltd.)**.

- **Định hướng ngôn ngữ:** Toàn bộ mã nguồn, cấu trúc thư mục, tên lớp/biến và tài liệu kỹ thuật được viết bằng **tiếng Anh**; giao diện và nội dung hiển thị cho người dùng cuối được viết bằng **tiếng Nhật** để phù hợp với khách hàng Nhật Bản.
- **Mục tiêu tổng thể:** Khởi tạo nền tảng web giới thiệu doanh nghiệp bằng **Java Spring Boot**, chuẩn bị dữ liệu khách hàng mẫu và từng bước phát triển các module nghiệp vụ, trong đó trọng tâm phụ trách là **Module Theo dõi đơn hàng (Journey / Shipment Tracking)**.

---

## 2. Nội dung thực hiện (Tuần 1)

### 2.1. Chuẩn bị dữ liệu khách hàng mẫu
- Tạo file [`data/customers.csv`](data/customers.csv) gồm **50 hồ sơ khách hàng Nhật Bản mẫu** (`CUS001` – `CUS050`) với đầy đủ thông tin (họ tên tiếng Nhật, email `.jp`, số điện thoại theo chuẩn Nhật Bản, tỉnh/thành phố, hạng thành viên, mức chi tiêu bằng JPY và ngày tạo).

### 2.2. Xây dựng Website giới thiệu công ty Ichigo Logistics
- Thiết lập dự án **Spring Boot 3.4.2** với Maven (`pom.xml`) và cấu trúc MVC rõ ràng (`controller`, `service`, `model`, `templates`, `static`):
  - **Trang chủ (`GET /`):** Trình bày sứ mệnh (*一期一会の心で、日本の物流をつなぐ*), các chỉ số quy mô (2004, 18 trung tâm, 320 phương tiện, 99.6% đúng giờ), triết lý doanh nghiệp, lời chào từ đại diện pháp luật, 4 nhóm dịch vụ logistics (幹線輸送・チャーター便, コールドチェーン, 倉庫保管・3PL, ラストワンマイル配送), lịch sử gần đây, bảng thông tin công ty (`会社概要`) và các điểm trung chuyển chính (`主要拠点案内`).
  - **Trang giới thiệu công ty (`GET /about`):** Hiển thị đầy đủ quy mô doanh nghiệp, bảng thông tin pháp lý và danh sách các trung tâm logistics tại Tokyo, Osaka, Nagoya, Fukuoka.
  - **Trang lịch sử phát triển (`GET /history`):** Dòng thời gian chi tiết từ khi thành lập năm 2004 tại Tokyo đến dự án xanh `ICHIGO GREEN 2030` năm 2026.
- Tái sử dụng layout qua Thymeleaf fragments (`templates/fragments/layout.html`) và thiết kế giao diện responsive bằng CSS (`src/main/resources/static/css/style.css`) cùng logo SVG (`src/main/resources/static/images/logo.svg`).

### 2.3. Kiểm thử & chuẩn bị lưu trữ mã nguồn
- Viết bài kiểm thử tích hợp [`CompanyControllerTest.java`](src/test/java/com/ichigo/logistics/CompanyControllerTest.java) dùng `MockMvc` cho 3 đường dẫn `/`, `/about`, `/history` (kết quả chạy `mvn test`: **3/3 test pass**).
- Tạo file [`.gitignore`](.gitignore) để loại bỏ thư mục build (`target/`), file cấu hình IDE, log và thư mục tạm trước khi đẩy mã nguồn lên GitHub.

### 2.4. Nghiên cứu Module Theo dõi đơn hàng (Journey / Shipment Tracking)
- Phân tích mục đích nghiệp vụ của module theo dõi hành trình đơn hàng (giảm lượng yêu cầu hỗ trợ *"Where Is My Order?"*, tăng tính minh bạch, cảnh báo chậm trễ/ngoại lệ sớm, đáp ứng kỳ vọng giao nhận tại thị trường Nhật Bản).
- Tìm hiểu quy trình chuẩn (tạo mã vận đơn → ghi nhận sự kiện quét tại các điểm trung chuyển → đánh giá ngoại lệ/ETA → đẩy cập nhật thời gian thực qua `SseEmitter` hoặc WebSocket trong Spring → hiển thị timeline cho khách hàng).
- *(Ghi chú: Phần mã nguồn triển khai module Theo dõi đơn hàng chưa viết trong tuần 1, dự kiến thực hiện ở giai đoạn tiếp theo.)*

---

## 3. Hình ảnh website

### Trang chủ — Phần đầu (Hero & Chỉ số nổi bật)
![Trang chủ Ichigo Logistics - Hero](docs/images/home-hero.png)

### Trang chủ — Toàn trang
![Trang chủ Ichigo Logistics - Toàn trang](docs/images/home-full.png)

### Trang Giới thiệu & Mạng lưới chi nhánh (`/about`)
![Trang giới thiệu công ty Ichigo Logistics](docs/images/about.png)

### Trang Lịch sử phát triển (`/history`)
![Trang lịch sử phát triển Ichigo Logistics](docs/images/history.png)

---

## 4. Hướng dẫn chạy dự án cục bộ

Yêu cầu môi trường: **JDK 17+** và **Maven 3.9+**.

```bash
# Clone dự án từ GitHub
git clone https://github.com/khangprodepzai123/LogisticKhachNhatBan.git
cd LogisticKhachNhatBan

# Chạy kiểm thử
mvn test

# Khởi chạy ứng dụng web tại http://localhost:8080
mvn spring-boot:run
```
