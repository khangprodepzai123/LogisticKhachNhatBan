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

## 3. Báo cáo & Tài liệu Tuần 2 (`BaiTuan2/`)

Trong tuần 2, dự án đã triển khai phiên bản đơn giản của **Module Theo dõi đơn hàng (`/tracking`)** (dữ liệu mẫu trong bộ nhớ, kèm kiểm thử `TrackingControllerTest` — tổng `mvn test`: **6/6 pass**) và tổng hợp thành 4 tài liệu trong thư mục [`BaiTuan2/`](BaiTuan2/):

### 3.1. Các file / class / hàm đã thêm cho Module Theo dõi đơn hàng (`/tracking`)

| File / Class | Hàm / Thành phần chính | Chức năng ngắn gọn |
| :--- | :--- | :--- |
| [`TrackingEvent.java`](src/main/java/com/ichigo/logistics/model/TrackingEvent.java) | `getTimestamp()`, `getLocation()`, `getStatus()`, `getNote()` | Model lưu 1 mốc hành trình vận chuyển. |
| [`Shipment.java`](src/main/java/com/ichigo/logistics/model/Shipment.java) | `getTrackingNumber()`, `getCurrentStatus()`, `getOrigin()`, `getDestination()`, `getEstimatedDelivery()`, `getEvents()` | Model lưu thông tin đơn hàng và danh sách lịch sử giao nhận. |
| [`TrackingService.java`](src/main/java/com/ichigo/logistics/service/TrackingService.java) | `findByTrackingNumber()`, `getSampleTrackingNumbers()` | Quản lý 3 đơn hàng mẫu (`ICH-2026-0001`–`0003`) trong `LinkedHashMap`, tra cứu không phân biệt hoa/thường và chặn `null`/rỗng. |
| [`TrackingController.java`](src/main/java/com/ichigo/logistics/controller/TrackingController.java) | `tracking()` (`GET /tracking?number=...`) | Nhận mã vận đơn, chuẩn hóa `trim()`, gắn `shipment` hoặc `notFound = true` vào `Model`. |
| [`tracking.html`](src/main/resources/templates/tracking.html) | Form `GET /tracking`, chip mã mẫu, `timeline` | Giao diện tra cứu tiếng Nhật, hiển thị tóm tắt đơn, lịch sử và thông báo không tìm thấy. |
| [`layout.html`](src/main/resources/templates/fragments/layout.html) & [`style.css`](src/main/resources/static/css/style.css) | Link menu `配送状況追跡`, CSS `.tracking-*` | Bổ sung điều hướng `/tracking` trên header/footer và style giao diện tra cứu. |
| [`TrackingControllerTest.java`](src/test/java/com/ichigo/logistics/TrackingControllerTest.java) | 3 test `MockMvc` | Kiểm thử mở trang `/tracking`, tra cứu chữ thường và trường hợp không tìm thấy mã. |

### 3.2. Tài liệu báo cáo Tuần 2 (`BaiTuan2/`)

| STT | File | Nội dung chính |
| :--- | :--- | :--- |
| 1 | [`Bai1_Tuan2.docx`](BaiTuan2/Bai1_Tuan2.docx) | **Bài bắt buộc 1 — Bộ 5 Prompt mẫu:** Thiết kế bộ 5 prompt chuẩn áp dụng cho module Theo dõi đơn hàng (`/tracking`) gồm lập bản đồ chức năng, đào sâu đoạn luồng, kiểm tra nhánh lỗi, kiểm chứng nhận định và vẽ sơ đồ kèm dẫn chứng code. |
| 2 | [`Bai2_Tuan2.docx`](BaiTuan2/Bai2_Tuan2.docx) | **Bài bắt buộc 2 — Sơ đồ luồng & đối chiếu code:** Minh chứng sơ đồ luồng của module Theo dõi đơn hàng kèm bảng đối chiếu từng bước với file/dòng code thật, kết quả Unit Test và trạng thái kiểm chứng. |
| 3 | [`Bai3morong_Tuan2.docx`](BaiTuan2/Bai3morong_tuan2.docx) | **Bài mở rộng 3 — Cải tiến một prompt tệ:** So sánh trực tiếp nguyên văn giữa prompt *Trước* (prompt tệ) và *Sau* (prompt đã cải tiến) cùng kết quả thực tế quan sát được và phân tích các thay đổi. |
| 4 | [`BaiThuchanh_tuan2.docx`](BaiTuan2/BaiThuchanh_tuan2.docx) | **Bài thực hành (Bài 4) — So sánh chất lượng prompt & đọc hiểu code bằng AI:** So sánh 3 cấp prompt (*Tệ – Khá – Tốt*), hỏi sâu nhiều lượt, kiểm tra giả định/nhận định và đối chiếu mã nguồn cho module `/tracking`. |

---

## 4. Hình ảnh website

### Trang chủ — Phần đầu (Hero & Chỉ số nổi bật)
![Trang chủ Ichigo Logistics - Hero](Evidence/home-hero.png)

### Trang chủ — Toàn trang
![Trang chủ Ichigo Logistics - Toàn trang](Evidence/home-full.png)

### Trang Giới thiệu & Mạng lưới chi nhánh (`/about`)
![Trang giới thiệu công ty Ichigo Logistics](Evidence/about.png)

### Trang Lịch sử phát triển (`/history`)
![Trang lịch sử phát triển Ichigo Logistics](Evidence/history.png)

---

## 5. Hướng dẫn chạy dự án cục bộ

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
