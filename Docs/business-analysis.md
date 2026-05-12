# BÁO CÁO PHÂN TÍCH NGHIỆP VỤ, BUSINESS VÀ HƯỚNG PHÁT TRIỂN DỰ ÁN

## Dự án: Nền tảng chuyển đổi tài liệu Toán học sang LaTeX

---

# 1. Giới thiệu tổng quan dự án

## 1.1. Bối cảnh hình thành dự án

Trong lĩnh vực giáo dục, đặc biệt là Toán học, LaTeX là một công cụ rất phổ biến để biên soạn đề thi, giáo trình, sách tham khảo, tài liệu học tập và ngân hàng câu hỏi. LaTeX giúp trình bày công thức toán học đẹp, chuẩn, dễ tái sử dụng và phù hợp với xuất bản chuyên nghiệp.

Tuy nhiên, việc biên soạn tài liệu Toán bằng LaTeX hiện nay vẫn còn gặp nhiều khó khăn. Giáo viên, trung tâm luyện thi, sinh viên sư phạm hoặc người làm sách thường phải nhập lại nội dung thủ công từ file PDF, DOCX hoặc tài liệu scan. Quá trình này mất rất nhiều thời gian, đặc biệt với các tài liệu có nhiều công thức, hình vẽ hình học, bảng biểu, lời giải và định dạng phức tạp.

Từ thực tế đó, dự án được đề xuất nhằm xây dựng một nền tảng SaaS hỗ trợ người dùng upload tài liệu Toán học và tự động chuyển đổi sang LaTeX theo template chuẩn.

## 1.2. Tên sản phẩm đề xuất

Một số tên sản phẩm có thể sử dụng:

```text
LatexConverter SaaS
LatexConverter SaaS
Math2LaTeX
PDF2TeX Pro
LaTeXExam Converter
```

Trong báo cáo này, sản phẩm tạm gọi là:

```text
LatexConverter SaaS
```

## 1.3. Mục tiêu tổng quát

Mục tiêu của dự án là xây dựng một web app cho phép người dùng:

```text
Upload PDF/DOCX đề thi hoặc tài liệu Toán
→ hệ thống tự động nhận diện nội dung
→ trích xuất công thức, hình ảnh, lời giải
→ chuyển đổi sang LaTeX theo template chuẩn
→ sinh ra bộ file hoàn chỉnh để tải về
```

Bộ file đầu ra có thể bao gồm:

```text
main.tex
style.sty
file đáp án/lời giải
thư mục hình ảnh
file PDF đã compile
file ZIP tổng hợp
log lỗi nếu có
JSON trung gian phục vụ chỉnh sửa
```

## 1.4. Tầm nhìn sản phẩm

Dự án không chỉ là một công cụ convert file đơn giản, mà có thể phát triển thành một nền tảng xử lý tài liệu học thuật chuyên biệt, tập trung trước tiên vào môn Toán và sau đó mở rộng sang các môn học hoặc loại tài liệu khác.

Tầm nhìn dài hạn của sản phẩm là trở thành nền tảng hỗ trợ giáo viên, trung tâm giáo dục và nhà xuất bản trong việc số hóa, chuẩn hóa, biên soạn và tái sử dụng tài liệu học tập.

---

# 2. Phân tích vấn đề nghiệp vụ

## 2.1. Vấn đề hiện tại của người dùng

Hiện nay, nhiều giáo viên và đơn vị giáo dục gặp các vấn đề sau:

```text
Phải gõ lại đề thi từ PDF hoặc file ảnh
Mất nhiều thời gian nhập công thức Toán
Khó chuyển tài liệu từ Word/PDF sang LaTeX
Cắt hình ảnh thủ công mất công
Khó tách phần đề và phần lời giải
Dễ sai định dạng khi copy nội dung
Mỗi người dùng một template khác nhau, thiếu chuẩn hóa
Compile LaTeX thường gặp lỗi nhưng khó sửa
```

Đặc biệt, với các tài liệu Toán học, các thành phần như công thức, ký hiệu, hệ phương trình, hình học, bảng biến thiên hoặc đồ thị thường khó xử lý hơn văn bản thông thường.

## 2.2. Nỗi đau chính của người dùng

Các pain points lớn nhất gồm:

```text
Tốn thời gian
Dễ sai công thức
Khó chuẩn hóa format
Không tận dụng lại được tài liệu cũ
Mất công chỉnh sửa sau khi convert
Không có quy trình tự động từ upload đến xuất bản
```

Với giáo viên hoặc trung tâm luyện thi có số lượng tài liệu lớn, việc gõ lại thủ công có thể mất nhiều ngày hoặc nhiều tuần.

## 2.3. Cơ hội sản phẩm

Nếu hệ thống có thể chuyển đổi tài liệu Toán sang LaTeX với độ chính xác đủ tốt, sản phẩm sẽ tạo ra giá trị rất rõ ràng:

```text
Giảm thời gian biên soạn tài liệu
Giảm chi phí thuê người gõ lại đề
Chuẩn hóa template tài liệu
Tăng tốc quá trình xuất bản đề thi, sách, giáo trình
Tạo nền tảng cho ngân hàng câu hỏi số hóa
```

Đây là một nhu cầu tương đối chuyên biệt nhưng có giá trị cao, nhất là đối với giáo viên, trung tâm luyện thi và nhà xuất bản.

---

# 3. Đối tượng người dùng

## 3.1. Nhóm người dùng chính

Nhóm người dùng chính của hệ thống gồm:

```text
Giáo viên Toán
Người soạn đề thi
Trung tâm luyện thi
Sinh viên sư phạm
Nhà xuất bản sách tham khảo
Người quản lý ngân hàng câu hỏi
Admin cộng đồng học liệu
```

Đây là nhóm có nhu cầu thường xuyên biên soạn, chỉnh sửa, chuẩn hóa và xuất bản tài liệu Toán.

## 3.2. Nhóm người dùng phụ

Ngoài nhóm chính, sản phẩm cũng có thể phục vụ:

```text
Học sinh muốn chuyển tài liệu sang LaTeX
Freelancer nhận gõ đề
Người làm tài liệu học tập cá nhân
Người nghiên cứu hoặc biên soạn tài liệu khoa học
```

Nhóm này có tần suất sử dụng thấp hơn nhưng vẫn có thể tạo ra doanh thu thông qua credit lẻ hoặc gói cơ bản.

## 3.3. Nhóm quản trị hệ thống

Admin hệ thống có nhiệm vụ quản lý:

```text
Người dùng
Gói cước
Credit
Thanh toán
Job chuyển đổi
Template
Log lỗi
File upload
Doanh thu
Chỉ số vận hành
```

Admin đóng vai trò quan trọng trong giai đoạn đầu, đặc biệt khi hệ thống chưa tích hợp thanh toán tự động và vẫn cần cộng credit thủ công.

---

# 4. Giá trị kinh doanh của sản phẩm

## 4.1. Giá trị đối với người dùng

Sản phẩm mang lại các giá trị sau:

```text
Tiết kiệm thời gian nhập liệu
Giảm lỗi khi gõ công thức
Tự động tách đề và lời giải
Tự động sinh cấu trúc LaTeX
Có thể chỉnh sửa trực tiếp trên trình duyệt
Dễ dàng compile PDF
Tải về bộ file hoàn chỉnh
Tái sử dụng template cho nhiều tài liệu
```

Thay vì mất nhiều giờ để gõ lại một đề thi dài, người dùng có thể upload tài liệu, nhận bản LaTeX sơ bộ, chỉnh sửa lại một phần nhỏ và xuất file hoàn chỉnh.

## 4.2. Giá trị đối với tổ chức giáo dục

Với trung tâm luyện thi, nhà xuất bản hoặc đơn vị sở hữu nhiều tài liệu, sản phẩm giúp:

```text
Chuẩn hóa format đề thi
Tạo quy trình số hóa tài liệu
Giảm chi phí nhân sự nhập liệu
Quản lý tài liệu theo project
Hỗ trợ xây dựng ngân hàng câu hỏi
Tăng tốc độ sản xuất tài liệu mới
```

## 4.3. Lợi thế cạnh tranh tiềm năng

Sản phẩm có thể tạo lợi thế cạnh tranh nếu tập trung vào thị trường ngách là tài liệu Toán học tiếng Việt.

Một số lợi thế có thể xây dựng:

```text
Template LaTeX phù hợp giáo viên Việt Nam
Hỗ trợ cấu trúc đề thi, bài tập, lời giải
Tối ưu cho tài liệu Toán có công thức
Hỗ trợ hình học, ảnh, bảng biểu
Có editor và compile PDF trực tiếp
Có credit system phù hợp chi phí OCR/AI
```

Thay vì cạnh tranh trực tiếp với các công cụ OCR tổng quát, sản phẩm nên định vị là nền tảng chuyên biệt cho tài liệu Toán và đề thi.

---

# 5. Phạm vi dự án

## 5.1. Phạm vi trong giai đoạn đầu

Các chức năng nên nằm trong phạm vi phát triển ban đầu:

```text
Đăng ký, đăng nhập
Upload PDF/DOCX
Tạo conversion job
Xử lý OCR hoặc extract text
Sinh LaTeX theo template mặc định
Download ZIP
Quản lý project
Quản lý job
Admin xem user và job
Credit thủ công
```

Mục tiêu giai đoạn đầu không phải là xây dựng một hệ thống hoàn hảo, mà là chứng minh được giá trị cốt lõi: chuyển đổi tài liệu sang LaTeX đủ tốt để người dùng tiết kiệm thời gian.

## 5.2. Phạm vi chưa nên làm ngay

Các chức năng chưa nên đưa vào MVP:

```text
Mobile app
Realtime collaboration như Google Docs
Marketplace bán template
AI tự giải toán
Hỗ trợ tất cả môn học
Hỗ trợ mọi ngôn ngữ
Public API cho developer
Team workspace phức tạp
Thanh toán tự động ngay từ đầu
```

Những chức năng này có thể phát triển sau khi sản phẩm đã chứng minh được khả năng convert và có nhóm người dùng trả tiền đầu tiên.

---

# 6. Phân tích nghiệp vụ hệ thống

## 6.1. Quy trình nghiệp vụ tổng quát

Quy trình sử dụng hệ thống của user như sau:

```text
User đăng ký/đăng nhập
→ vào dashboard
→ upload file PDF/DOCX
→ hệ thống kiểm tra file
→ user chọn template
→ hệ thống tạo conversion job
→ kiểm tra credit
→ đưa job vào queue
→ worker xử lý OCR/document parsing
→ sinh JSON trung gian
→ render LaTeX
→ compile PDF nếu cần
→ lưu output
→ user preview/chỉnh sửa/tải ZIP
```

## 6.2. Quy trình xử lý file

Khi user upload file, hệ thống cần thực hiện:

```text
Kiểm tra định dạng file
Kiểm tra dung lượng file
Kiểm tra số trang
Kiểm tra file có password hay không
Phân loại file scan hoặc text-based
Tạo bản ghi uploaded_files
Lưu file lên storage
Tạo conversion job
```

Sau đó job được đưa vào queue để worker xử lý bất đồng bộ.

## 6.3. Quy trình chuyển đổi

Quy trình chuyển đổi gồm các bước chính:

```text
Detect loại tài liệu
Extract text
Nhận diện công thức
Extract/crop hình ảnh
Nhận diện layout
Tách chương, mục, bài
Tách đề và lời giải
Chuẩn hóa nội dung
Sinh JSON trung gian
Render LaTeX theo template
Validate cú pháp LaTeX
Compile PDF
Đóng gói ZIP
```

## 6.4. Quy trình quản lý credit

Do chi phí xử lý phụ thuộc vào số trang và loại file, hệ thống nên sử dụng mô hình credit.

Ví dụ:

```text
PDF text-based: 1 credit/trang
PDF scan: 3 credit/trang
High accuracy OCR: 5 credit/trang
Compile PDF: 1 credit/lần
AI cleanup: 1-2 credit/bài
```

Quy trình credit:

```text
User upload file
→ hệ thống ước tính số credit cần dùng
→ kiểm tra số dư
→ giữ credit tạm thời
→ job xử lý thành công thì trừ credit
→ job fail do hệ thống thì hoàn credit
→ ghi nhận vào credit_transactions
```

## 6.5. Quy trình admin vận hành

Admin có thể:

```text
Xem danh sách user
Cộng/trừ credit thủ công
Xem danh sách job
Retry job lỗi
Cancel job
Xem log OCR
Xem file đầu vào và output
Quản lý template
Xác nhận thanh toán thủ công
Theo dõi doanh thu
```

Giai đoạn đầu, admin dashboard rất quan trọng vì giúp đội phát triển theo dõi lỗi thực tế và cải thiện chất lượng convert.

---

# 7. Các module chức năng chính

## 7.1. Module Authentication

Chức năng:

```text
Đăng ký tài khoản
Đăng nhập
Đăng xuất
Quên mật khẩu
Đổi mật khẩu
Xác thực email
Đăng nhập bằng Google
Phân quyền user/admin
```

Role đề xuất:

```text
GUEST
USER_FREE
USER_PAID
TEAM_OWNER
TEAM_MEMBER
ADMIN
SUPER_ADMIN
```

User story tiêu biểu:

```text
Là người dùng mới,
tôi muốn đăng ký tài khoản,
để có thể sử dụng tính năng chuyển đổi tài liệu.
```

Acceptance criteria:

```text
User nhập email và password
Hệ thống kiểm tra email chưa tồn tại
Password được mã hóa bằng BCrypt
Gửi email xác thực
User chỉ sử dụng đầy đủ chức năng sau khi xác thực email
```

## 7.2. Module User Dashboard

Dashboard hiển thị:

```text
Số credit còn lại
Gói hiện tại
Số tài liệu đã upload
Số trang đã convert
Job đang xử lý
Job thành công
Job thất bại
Lịch sử thanh toán
```

Các màn hình chính:

```text
/dashboard
/projects
/jobs
/billing
/templates
/settings
```

## 7.3. Module Upload File

User có thể upload:

```text
PDF
DOCX
PNG/JPG ở phase sau
ZIP chứa nhiều file ở phase sau
```

Validate file:

```text
Định dạng file
Dung lượng file
Số trang
File có bị lỗi không
File có password không
File scan hay text-based
```

Giới hạn đề xuất:

```text
Free: tối đa 10 trang/file
Basic: tối đa 50 trang/file
Pro: tối đa 300 trang/file
Team: tối đa 1000 trang/file
```

## 7.4. Module Conversion Job

Đây là module quan trọng nhất của hệ thống.

Trạng thái job:

```text
CREATED
UPLOADED
WAITING
PROCESSING
OCR_PROCESSING
AI_PROCESSING
LATEX_RENDERING
COMPILING
SUCCESS
FAILED
CANCELLED
```

Output của job:

```text
LaTeX source
PDF preview
ZIP package
Ảnh đã crop
Log lỗi
JSON trung gian
```

## 7.5. Module OCR / Document Parsing

Mục tiêu là chuyển file đầu vào thành dữ liệu có cấu trúc.

Ví dụ JSON trung gian:

```json
{
  "chapter": "Năm 2011",
  "section": "Đề thi vào lớp 10 Chuyên Toán TPHCM năm 2011",
  "problems": [
    {
      "index": 1,
      "statement": "Nội dung bài toán...",
      "solution": "Lời giải...",
      "images": []
    }
  ]
}
```

Các loại tài liệu cần xử lý:

```text
PDF text-based
PDF scan
DOCX
PDF có công thức
PDF có hình học
PDF có bảng biểu
```

## 7.6. Module Template Engine

Template quyết định định dạng đầu ra LaTeX.

Template gồm:

```text
Tên template
Mô tả
File style.sty
Header LaTeX
Format chapter
Format section
Format bài tập
Format lời giải
Format hình ảnh
Format đáp án
```

Ví dụ template:

```latex
\chapter{ {{chapter}} }
\Opensolutionfile{ansbook}[ans/{{year}}]

\section{ {{section}} }

{% for problem in problems %}
\begin{bt}
{{problem.statement}}

\loigiai{
{{problem.solution}}
}
\end{bt}
{% endfor %}

\Closesolutionfile{ansbook}
```

## 7.7. Module LaTeX Editor

Chức năng:

```text
Xem LaTeX đã sinh
Chỉnh sửa trực tiếp
Auto-save
Compile lại
Xem PDF preview
Xem lỗi compile
Restore version cũ
```

Công nghệ đề xuất:

```text
Monaco Editor
PDF.js
WebSocket hoặc polling
Version history
```

## 7.8. Module Compile PDF

Yêu cầu:

```text
User bấm compile
Hệ thống chạy xelatex/pdflatex/lualatex
Trả file PDF
Nếu lỗi, hiển thị dòng lỗi
```

Vấn đề bảo mật:

```text
Không chạy LaTeX trực tiếp trên server chính
Chạy trong Docker sandbox
Giới hạn CPU/RAM
Giới hạn thời gian compile
Không cho truy cập file hệ thống
```

## 7.9. Module Billing & Credit

Mô hình đề xuất:

```text
Subscription + Credit
```

Gói đề xuất:

```text
Free:
10 trang/tháng

Basic:
99.000đ/tháng
300 credit

Pro:
249.000đ/tháng
1000 credit

Team:
599.000đ/tháng
3000 credit

Enterprise:
Liên hệ
```

Thanh toán:

```text
Giai đoạn đầu: chuyển khoản thủ công, admin cộng credit
Giai đoạn sau: MoMo, VNPay, Stripe
```

## 7.10. Module Admin Dashboard

Admin quản lý:

```text
User
Job
Payment
Credit
Template
Log
Dashboard chỉ số
```

Các chỉ số admin cần theo dõi:

```text
Tổng user
User mới hôm nay
User active tháng
Tổng job
Tỉ lệ job thành công
Tỉ lệ job lỗi
Tổng trang xử lý
Doanh thu tháng
Chi phí AI/OCR
Lợi nhuận gộp
```

---

# 8. Thiết kế dữ liệu sơ bộ

## 8.1. Bảng users

```text
id
email
password_hash
full_name
role
status
email_verified
created_at
updated_at
```

## 8.2. Bảng plans

```text
id
name
price
monthly_credits
max_file_size
max_pages_per_file
allow_high_accuracy
allow_batch
created_at
```

## 8.3. Bảng subscriptions

```text
id
user_id
plan_id
status
start_date
end_date
auto_renew
created_at
```

## 8.4. Bảng credit_transactions

```text
id
user_id
type
amount
balance_after
reason
job_id
payment_id
created_at
```

## 8.5. Bảng uploaded_files

```text
id
user_id
original_name
file_type
file_size
page_count
storage_url
status
created_at
```

## 8.6. Bảng conversion_jobs

```text
id
user_id
file_id
template_id
status
mode
credit_cost
error_message
started_at
finished_at
created_at
```

## 8.7. Bảng output_files

```text
id
job_id
type
file_name
storage_url
created_at
```

## 8.8. Bảng templates

```text
id
user_id
name
description
sty_file_url
template_content
is_public
created_at
updated_at
```

---

# 9. API chính của hệ thống

## 9.1. Auth API

```text
POST /api/auth/register
POST /api/auth/login
POST /api/auth/logout
POST /api/auth/forgot-password
POST /api/auth/reset-password
GET  /api/auth/me
```

## 9.2. File API

```text
POST /api/files/upload
GET  /api/files
GET  /api/files/{id}
DELETE /api/files/{id}
```

## 9.3. Conversion API

```text
POST /api/conversions
GET  /api/conversions
GET  /api/conversions/{id}
POST /api/conversions/{id}/retry
POST /api/conversions/{id}/cancel
GET  /api/conversions/{id}/download
```

## 9.4. Template API

```text
GET  /api/templates
POST /api/templates
PUT  /api/templates/{id}
DELETE /api/templates/{id}
```

## 9.5. Billing API

```text
GET  /api/billing/plan
GET  /api/billing/transactions
POST /api/billing/create-payment
POST /api/billing/webhook
```

## 9.6. Admin API

```text
GET  /api/admin/users
GET  /api/admin/jobs
GET  /api/admin/payments
GET  /api/admin/dashboard
POST /api/admin/users/{id}/add-credit
```

---

# 10. Kiến trúc hệ thống đề xuất

## 10.1. Stack công nghệ

Stack đề xuất:

```text
Frontend:
ReactJS + TypeScript

Backend chính:
Java Spring Boot + Maven

Database:
SQL Server

AI/OCR Service:
Python + FastAPI

Queue:
Redis Queue hoặc RabbitMQ

Storage:
MinIO hoặc AWS S3

PDF/LaTeX Compiler:
Docker + TeX Live

Payment:
MoMo / VNPay / Stripe
```

## 10.2. Kiến trúc tổng thể

```text
[React Frontend]
       ↓
[Spring Boot API]
       ↓
[SQL Server Database]
       ↓
[Queue: Redis/RabbitMQ]
       ↓
[Python OCR/AI Worker]
       ↓
[Storage: S3/MinIO]
       ↓
[Docker LaTeX Compiler]
```

## 10.3. Phân chia trách nhiệm

Spring Boot phụ trách:

```text
Authentication
Authorization
User management
Project management
Billing
Credit
Admin dashboard
API chính
Permission
```

Python service phụ trách:

```text
OCR
Document parsing
Math recognition
Layout analysis
Image extraction
Render LaTeX
AI cleanup
```

Lý do tách Python service là vì hệ sinh thái OCR, AI, xử lý ảnh và xử lý tài liệu của Python mạnh hơn, dễ thử nghiệm và dễ thay đổi model hơn.

---

# 11. Yêu cầu phi chức năng

## 11.1. Performance

Yêu cầu hiệu năng:

```text
File nhỏ dưới 10 trang xử lý trong khoảng 1-3 phút
File lớn xử lý nền
Dashboard load không quá 2 giây
Upload có thể hỗ trợ resume ở phase sau
Job status cập nhật gần realtime
```

## 11.2. Security

Yêu cầu bảo mật:

```text
Mã hóa password bằng BCrypt
Sử dụng JWT hoặc session cookie bảo mật
Rate limit API
Validate file upload
Scan file upload
Không expose file private
Compile LaTeX trong sandbox
Log admin action
Phân quyền rõ user/admin
```

## 11.3. Scalability

Yêu cầu mở rộng:

```text
Worker có thể scale ngang
Queue tách khỏi API chính
Storage tách khỏi server
Database có index đầy đủ
Job xử lý async
Có thể tách service khi tải tăng
```

## 11.4. Reliability

Yêu cầu ổn định:

```text
Job lỗi có thể retry
Không trừ credit nếu job fail do hệ thống
Có log chi tiết
Có backup database
Có monitoring
Có cảnh báo khi queue bị nghẽn
```

---

# 12. Mô hình kinh doanh

## 12.1. Mô hình doanh thu

Sản phẩm nên kết hợp hai mô hình:

```text
Subscription
Credit-based usage
```

Lý do là vì chi phí xử lý phụ thuộc trực tiếp vào số trang, loại file và độ phức tạp của OCR. Nếu chỉ thu phí cố định hàng tháng, hệ thống có thể bị lỗ khi user xử lý quá nhiều file scan hoặc tài liệu phức tạp.

## 12.2. Gói dịch vụ đề xuất

```text
Free:
10 trang/tháng
Phù hợp để trải nghiệm

Basic:
99.000đ/tháng
300 credit
Phù hợp giáo viên cá nhân

Pro:
249.000đ/tháng
1000 credit
Phù hợp người soạn đề thường xuyên

Team:
599.000đ/tháng
3000 credit
Phù hợp trung tâm nhỏ

Enterprise:
Liên hệ
Phù hợp trung tâm lớn, nhà xuất bản, tổ chức giáo dục
```

## 12.3. Chiến lược kiếm tiền ban đầu

Giai đoạn đầu nên tập trung vào giáo viên Toán và người soạn đề.

Chiến lược phù hợp:

```text
Cho dùng thử miễn phí với số trang giới hạn
Bán gói Basic và Pro
Cho mua thêm credit
Nhận xử lý tài liệu số lượng lớn thủ công
Bán template LaTeX chuẩn
```

## 12.4. Chiến lược mở rộng doanh thu

Sau khi sản phẩm ổn định, có thể mở rộng:

```text
Gói Team cho trung tâm luyện thi
Gói Enterprise cho nhà xuất bản
API cho bên thứ ba
Marketplace template
Dịch vụ convert tài liệu số lượng lớn
Gói lưu trữ ngân hàng đề
Gói chỉnh sửa thủ công sau OCR
```

---

# 13. KPI cần theo dõi

## 13.1. Product KPI

```text
Số user đăng ký
Tỉ lệ user upload file đầu tiên
Tỉ lệ job thành công
Tỉ lệ user download output
Tỉ lệ user quay lại
Số trang xử lý mỗi ngày
Tỉ lệ user chuyển từ Free sang Paid
```

## 13.2. Business KPI

```text
MRR - doanh thu định kỳ tháng
ARPU - doanh thu trung bình mỗi user
CAC - chi phí có được khách hàng
Churn rate - tỉ lệ hủy gói
Gross margin - biên lợi nhuận gộp
Conversion rate từ trial sang paid
```

## 13.3. Technical KPI

```text
Thời gian xử lý trung bình mỗi trang
Tỉ lệ OCR sai
Tỉ lệ compile lỗi
Tỉ lệ job fail
Chi phí AI/OCR mỗi trang
Tỉ lệ retry job
Thời gian queue trung bình
```

Các KPI này giúp đội phát triển biết sản phẩm có đang tạo giá trị thực sự hay không, đồng thời kiểm soát được chi phí vận hành.

---

# 14. Rủi ro và giải pháp

## 14.1. Rủi ro OCR công thức không chính xác

Đây là rủi ro lớn nhất của dự án. Nếu công thức sai quá nhiều, người dùng vẫn phải sửa thủ công và sản phẩm sẽ giảm giá trị.

Giải pháp:

```text
Tập trung trước vào một số dạng tài liệu phổ biến
Cho user chỉnh sửa online
Có chế độ high accuracy
Cho preview từng bài
Lưu version
Thu thập lỗi để cải thiện model/parser
```

## 14.2. Rủi ro chi phí AI/OCR cao

Nếu chi phí xử lý cao hơn doanh thu, mô hình kinh doanh sẽ không bền vững.

Giải pháp:

```text
Phân biệt PDF text-based và PDF scan
Dùng credit theo số trang
Giới hạn free user
Có giới hạn file lớn
Tối ưu batch processing
Cache kết quả
Theo dõi chi phí mỗi job
```

## 14.3. Rủi ro LaTeX compile lỗi

LaTeX rất dễ lỗi nếu template hoặc nội dung sinh ra không hợp lệ.

Giải pháp:

```text
Template chuẩn
Validate cú pháp trước compile
Parser log lỗi
Hiển thị lỗi dễ hiểu cho user
Có gợi ý sửa lỗi bằng AI ở phase sau
Dùng Docker sandbox để compile an toàn
```

## 14.4. Rủi ro file upload độc hại

User có thể upload file lỗi, file có mã độc hoặc LaTeX nguy hiểm.

Giải pháp:

```text
Scan file upload
Giới hạn định dạng
Không chạy file trực tiếp trên server chính
Sandbox compile
Giới hạn CPU/RAM/thời gian
Không cho container truy cập mạng hoặc file hệ thống
```

## 14.5. Rủi ro sản phẩm làm quá rộng

Nếu làm quá nhiều tính năng ngay từ đầu, dự án dễ bị chậm, tốn chi phí và không kiểm chứng được giá trị cốt lõi.

Giải pháp:

```text
Ưu tiên prototype convert
Sau đó mới làm MVP upload → convert → ZIP
Chưa làm billing tự động quá sớm
Chưa làm team workspace khi chưa có khách hàng tổ chức
Không mở rộng sang nhiều môn học ngay từ đầu
```

---

# 15. Lộ trình phát triển sản phẩm

## 15.1. Phase 0: Research & Prototype

Thời gian dự kiến:

```text
2-4 tuần
```

Mục tiêu:

```text
Kiểm tra khả năng convert thực tế
Test PDF scan
Test PDF text-based
Test DOCX
Test công thức toán
Test hình học
Test output LaTeX
```

Deliverables:

```text
Prototype Python convert 1 file mẫu
Sinh được main.tex
Sinh được file ảnh
Compile được PDF
Đánh giá độ chính xác
```

Giai đoạn này chưa cần login, billing hoặc dashboard phức tạp.

## 15.2. Phase 1: MVP Core

Thời gian dự kiến:

```text
6-8 tuần
```

Mục tiêu:

```text
User có thể đăng ký, upload file, convert và tải ZIP
```

Tính năng:

```text
Register/login
Upload PDF/DOCX
Tạo conversion job
Worker xử lý file
Sinh LaTeX
Download ZIP
Admin xem job
Credit thủ công
1-2 template mặc định
```

Không cần:

```text
Thanh toán tự động
Team workspace
Template builder nâng cao
API public
```

## 15.3. Phase 2: Editor & Compile

Thời gian dự kiến:

```text
4-6 tuần
```

Mục tiêu:

```text
User chỉnh sửa LaTeX online và compile PDF
```

Tính năng:

```text
Monaco Editor
Auto-save
Compile PDF
PDF preview
Hiển thị lỗi compile
Version history
```

## 15.4. Phase 3: Billing

Thời gian dự kiến:

```text
4-6 tuần
```

Mục tiêu:

```text
Bắt đầu kiếm tiền tự động
```

Tính năng:

```text
Plan Free/Basic/Pro
Credit system
Payment MoMo/VNPay
Invoice
Webhook
Admin quản lý giao dịch
```

## 15.5. Phase 4: Admin Pro

Thời gian dự kiến:

```text
3-5 tuần
```

Mục tiêu:

```text
Vận hành hệ thống dễ dàng
```

Tính năng:

```text
Dashboard doanh thu
Dashboard usage
Job retry
Log viewer
User management
Manual credit adjustment
Template management
```

## 15.6. Phase 5: Scale & Team

Thời gian dự kiến:

```text
6-10 tuần
```

Mục tiêu:

```text
Phục vụ trung tâm, nhà xuất bản và tổ chức giáo dục
```

Tính năng:

```text
Workspace
Team member
Shared templates
Batch convert
Priority queue
Enterprise plan
API key
```

---

# 16. MVP đề xuất

## 16.1. MVP nên có

MVP tối ưu nhất nên bao gồm:

```text
1. Register/login
2. Upload PDF/DOCX
3. Chọn template mặc định
4. Convert sang LaTeX dạng \begin{bt}...\loigiai{}...\end{bt}
5. Download ZIP
6. Admin xem user/job
7. Credit thủ công
```

## 16.2. MVP chưa cần có

MVP chưa nên làm:

```text
Thanh toán online
Editor quá nâng cao
Team workspace
Marketplace template
AI tự giải toán
API public
Mobile app
Realtime collaboration
```

## 16.3. Lý do chọn MVP này

Mục tiêu của MVP là kiểm chứng ba giả thuyết quan trọng:

```text
Người dùng có nhu cầu upload tài liệu để convert sang LaTeX
Hệ thống có thể convert đủ tốt để tiết kiệm thời gian
Người dùng sẵn sàng trả tiền nếu kết quả đủ hữu ích
```

Nếu chưa chứng minh được chất lượng convert, các tính năng như billing, team workspace hay marketplace đều chưa có nhiều giá trị.

---

# 17. Team phát triển đề xuất

## 17.1. Team tối thiểu nếu làm nghiêm túc

```text
1 Backend Java
1 Frontend React
1 Python/AI Engineer
1 DevOps part-time
1 QA part-time
1 BA/Product Owner
```

## 17.2. Nếu phát triển cá nhân

Nếu làm một mình, nên tập trung vào:

```text
Phase 0: Prototype convert
Phase 1: Upload → Convert → ZIP
Admin đơn giản
Credit thủ công
```

Các phần khó nhất khi làm solo:

```text
OCR/AI
Nhận diện công thức
Xử lý layout
Sandbox compile
DevOps và scaling
```

Vì vậy, nếu làm cá nhân, không nên xây quá nhiều chức năng SaaS ngay từ đầu. Cần ưu tiên chứng minh công nghệ chuyển đổi trước.

---

# 18. Định hướng phát triển dài hạn

## 18.1. Giai đoạn đầu: Công cụ convert chuyên biệt

Ở giai đoạn đầu, sản phẩm nên định vị là:

```text
Công cụ chuyển đổi đề thi Toán từ PDF/DOCX sang LaTeX
```

Tập trung vào:

```text
Đề thi
Bài tập
Lời giải
Template LaTeX phổ biến
Download ZIP
```

## 18.2. Giai đoạn giữa: Nền tảng biên soạn tài liệu

Khi có editor và compile online, sản phẩm có thể trở thành nền tảng biên soạn tài liệu Toán:

```text
Upload tài liệu
Convert sang LaTeX
Chỉnh sửa online
Compile PDF
Quản lý project
Quản lý template
```

## 18.3. Giai đoạn sau: Nền tảng học liệu cho tổ chức

Khi có team workspace, shared template, batch convert và API, sản phẩm có thể phục vụ:

```text
Trung tâm luyện thi
Nhà xuất bản
Tổ chức giáo dục
Đơn vị xây dựng ngân hàng câu hỏi
```

Đây là nhóm khách hàng có khả năng chi trả cao hơn user cá nhân.

---

# 19. Đánh giá tính khả thi

## 19.1. Tính khả thi về thị trường

Sản phẩm có thị trường ngách rõ ràng. Giáo viên, trung tâm luyện thi và người làm sách thường xuyên cần xử lý tài liệu Toán. Nếu sản phẩm giúp tiết kiệm thời gian thật, khả năng trả phí là có.

Tuy nhiên, thị trường này cần được kiểm chứng bằng prototype thực tế, vì mức độ sẵn sàng trả tiền phụ thuộc nhiều vào chất lượng convert.

## 19.2. Tính khả thi về công nghệ

Dự án khả thi về mặt kỹ thuật nhưng có độ khó cao ở các phần:

```text
OCR công thức
Tách layout tài liệu
Nhận diện hình học
Tách đề và lời giải
Sinh LaTeX ít lỗi
Compile ổn định
```

Các phần như auth, billing, dashboard, upload, project management tương đối tiêu chuẩn. Giá trị kỹ thuật cốt lõi nằm ở pipeline chuyển đổi tài liệu.

## 19.3. Tính khả thi về kinh doanh

Mô hình subscription kết hợp credit là hợp lý vì:

```text
Có doanh thu định kỳ
Kiểm soát được chi phí OCR/AI
Phù hợp với user dùng ít và dùng nhiều
Dễ mở rộng sang gói team/enterprise
```

Tuy nhiên, cần kiểm soát chặt gross margin, đặc biệt với file scan hoặc high accuracy OCR.

---

# 20. Kết luận và đề xuất

Dự án LatexConverter SaaS nên được phát triển theo hướng một nền tảng SaaS chuyên biệt cho chuyển đổi và biên soạn tài liệu Toán học bằng LaTeX.

Giá trị cốt lõi của sản phẩm không nằm ở các chức năng phụ như login, billing hay dashboard, mà nằm ở khả năng:

```text
Convert đúng nội dung
Giữ được công thức Toán
Tách đúng bài và lời giải
Sinh đúng format LaTeX
Compile được PDF
Tiết kiệm thời gian thật cho giáo viên
```

Hướng phát triển phù hợp nhất là:

```text
Phase 0: Prototype OCR/convert
Phase 1: MVP upload → convert → ZIP
Phase 2: Editor + compile
Phase 3: Billing
Phase 4: Admin nâng cao
Phase 5: Team + API + Enterprise
```

Stack công nghệ đề xuất:

```text
ReactJS + TypeScript
Java Spring Boot + Maven
SQL Server
Python FastAPI Worker
Redis/RabbitMQ
S3/MinIO
Docker TeX Live
MoMo/VNPay/Stripe
```

Trong giai đoạn đầu, đội phát triển nên ưu tiên kiểm chứng chất lượng chuyển đổi thực tế với các file mẫu của giáo viên. Nếu kết quả convert đủ tốt và người dùng chấp nhận chỉnh sửa một phần nhỏ thay vì gõ lại toàn bộ, sản phẩm có tiềm năng thương mại hóa tốt trong thị trường giáo dục và xuất bản tài liệu Toán học.
