# LatexConverter SaaS

> Tên sản phẩm triển khai: **LatexConverter SaaS** - nền tảng SaaS chuyển đổi tài liệu Toán học sang LaTeX theo template chuẩn.

## 📌 Giới thiệu

LatexConverter SaaS giúp giáo viên, trung tâm luyện thi, nhà xuất bản và người biên soạn tài liệu chuyển đổi file PDF/DOCX Toán học sang LaTeX nhanh hơn, chuẩn hơn và dễ tái sử dụng hơn.

Thay vì gõ lại thủ công, người dùng chỉ cần upload tài liệu, hệ thống sẽ xử lý OCR/parsing, sinh LaTeX theo template, compile PDF và đóng gói output để tải về.

## 🎯 Mục tiêu sản phẩm

- Rút ngắn thời gian số hóa đề thi và tài liệu Toán.
- Giảm lỗi nhập công thức, định dạng và cấu trúc tài liệu.
- Chuẩn hóa đầu ra LaTeX theo template dùng chung.
- Xây dựng nền tảng có thể mở rộng từ cá nhân sang tổ chức giáo dục.

## ❗ Vấn đề cần giải quyết

- Gõ lại đề từ PDF/ảnh mất nhiều giờ hoặc nhiều ngày.
- Công thức Toán khó nhập, dễ sai ký hiệu.
- Chuyển Word/PDF sang LaTeX thủ công thiếu ổn định.
- Cắt ảnh, tách đề và lời giải tốn nhiều công sức.
- Compile LaTeX thường lỗi, khó debug với người không chuyên.

## 👥 Đối tượng người dùng

- Nhóm chính: giáo viên Toán, người soạn đề, trung tâm luyện thi, sinh viên sư phạm, nhà xuất bản, quản trị ngân hàng câu hỏi.
- Nhóm phụ: học sinh, freelancer gõ đề, người biên soạn cá nhân, người nghiên cứu khoa học.
- Nhóm vận hành: admin quản lý user, credit, job, template, thanh toán, log và KPI.

## 💡 Giá trị mang lại

- Tiết kiệm thời gian nhập liệu và chuẩn hóa tài liệu.
- Giảm chi phí thuê gõ lại đề/giáo trình.
- Tăng tốc quy trình xuất bản đề thi, sách, giáo án.
- Tạo nền tảng dữ liệu có cấu trúc cho ngân hàng câu hỏi.
- Định vị thị trường ngách: tài liệu Toán tiếng Việt, đề thi + lời giải + template chuẩn.

## ✨ Tính năng chính

- Đăng ký/đăng nhập, phân quyền user/admin.
- Upload PDF/DOCX và kiểm tra chất lượng file.
- Tạo conversion job, xử lý bất đồng bộ qua queue.
- OCR/parsing tài liệu, nhận diện công thức và layout.
- Sinh JSON trung gian, render LaTeX theo template.
- Compile PDF trong sandbox an toàn.
- Preview, chỉnh sửa LaTeX, tải ZIP output hoàn chỉnh.
- Quản lý credit, lịch sử giao dịch và vận hành admin dashboard.

## 🚀 MVP Scope

**MVP nên có**

- Register/Login.
- Upload PDF/DOCX.
- Chọn template mặc định.
- Convert sang cấu trúc LaTeX đề - lời giải.
- Download ZIP output.
- Admin theo dõi user/job.
- Credit thủ công.

**MVP chưa cần**

- Thanh toán online tự động.
- Team workspace phức tạp.
- Marketplace template.
- Public API cho bên thứ ba.
- Mobile app và realtime collaboration.

## 🏗️ Kiến trúc hệ thống

```text
[React Frontend]
        |
        v
[Spring Boot API]
        |
        v
[SQL Server]
        |
        v
[Queue: Redis/RabbitMQ]
        |
        v
[Python OCR/AI Worker]
        |
        v
[Storage: S3/MinIO]
        |
        v
[Docker TeX Live Compiler]
```

Phân tách trách nhiệm:

- Spring Boot: auth, user/project management, billing, credit, admin API.
- Python FastAPI Worker: OCR, parser, nhận diện công thức, layout, render LaTeX, cleanup.
- Compiler service: chạy LaTeX trong container sandbox để bảo mật.

## 🧱 Tech Stack

| Layer | Công nghệ đề xuất |
|---|---|
| Frontend | ReactJS + TypeScript |
| Backend Core | Java Spring Boot + Maven |
| AI/OCR Service | Python + FastAPI |
| Database | SQL Server |
| Queue | Redis Queue hoặc RabbitMQ |
| Object Storage | MinIO hoặc AWS S3 |
| LaTeX Compiler | Docker + TeX Live |
| Payment (phase sau) | MoMo / VNPay / Stripe |

## 🔄 Workflow chuyển đổi tài liệu

1. User đăng ký/đăng nhập và vào dashboard.
2. Upload file PDF/DOCX.
3. Hệ thống validate định dạng, dung lượng, số trang, password, loại scan/text-based.
4. Ước tính credit cần dùng, kiểm tra số dư và giữ credit tạm thời.
5. Tạo conversion job và đẩy vào queue.
6. Worker thực hiện OCR/parsing, trích xuất ảnh/công thức/layout.
7. Sinh JSON trung gian và render LaTeX theo template.
8. Validate cú pháp, compile PDF (nếu chọn).
9. Lưu output: `.tex`, `.sty`, ảnh, log, PDF, ZIP.
10. User preview, chỉnh sửa, tải xuống; hệ thống trừ/hoàn credit theo trạng thái job.

## 🧩 Module chức năng

- Authentication: register/login, reset password, verify email, Google login, RBAC.
- User Dashboard: thống kê credit, plan, job, tài liệu, thanh toán.
- Upload File: upload + validate + phân loại tài liệu.
- Conversion Job: quản lý vòng đời job từ tạo mới tới thành công/thất bại.
- OCR/Document Parsing: chuyển tài liệu đầu vào thành dữ liệu có cấu trúc.
- Template Engine: điều khiển format LaTeX đầu ra.
- LaTeX Editor: chỉnh sửa online, autosave, version history, compile lại.
- Compile PDF: compile an toàn trong sandbox, trả log lỗi rõ ràng.
- Billing & Credit: subscription + credit usage.
- Admin Dashboard: vận hành user/job/payment/template và theo dõi KPI hệ thống.

## 🗄️ Database Design

| Bảng | Mục đích |
|---|---|
| `users` | Tài khoản, role, trạng thái xác thực |
| `plans` | Cấu hình gói dịch vụ và quota |
| `subscriptions` | Chu kỳ gói của user |
| `credit_transactions` | Nhật ký cộng/trừ/hoàn credit |
| `uploaded_files` | Metadata file đầu vào |
| `conversion_jobs` | Trạng thái và chi phí xử lý |
| `output_files` | Danh sách file đầu ra theo job |
| `templates` | Template LaTeX hệ thống hoặc user tạo |

Trạng thái job đề xuất: `CREATED`, `UPLOADED`, `WAITING`, `PROCESSING`, `OCR_PROCESSING`, `AI_PROCESSING`, `LATEX_RENDERING`, `COMPILING`, `SUCCESS`, `FAILED`, `CANCELLED`.

## 🔌 API Overview

**Auth API**

- `POST /api/auth/register`
- `POST /api/auth/login`
- `POST /api/auth/logout`
- `POST /api/auth/forgot-password`
- `POST /api/auth/reset-password`
- `GET /api/auth/me`

**File API**

- `POST /api/files/upload`
- `GET /api/files`
- `GET /api/files/{id}`
- `DELETE /api/files/{id}`

**Conversion API**

- `POST /api/conversions`
- `GET /api/conversions`
- `GET /api/conversions/{id}`
- `POST /api/conversions/{id}/retry`
- `POST /api/conversions/{id}/cancel`
- `GET /api/conversions/{id}/download`

**Template API**

- `GET /api/templates`
- `POST /api/templates`
- `PUT /api/templates/{id}`
- `DELETE /api/templates/{id}`

**Billing API**

- `GET /api/billing/plan`
- `GET /api/billing/transactions`
- `POST /api/billing/create-payment`
- `POST /api/billing/webhook`

**Admin API**

- `GET /api/admin/users`
- `GET /api/admin/jobs`
- `GET /api/admin/payments`
- `GET /api/admin/dashboard`
- `POST /api/admin/users/{id}/add-credit`

## 💳 Business Model & Pricing

Mô hình doanh thu: **Subscription + Credit-based usage**.

Định mức credit gợi ý:

- PDF text-based: `1 credit/trang`.
- PDF scan: `3 credit/trang`.
- OCR độ chính xác cao: `5 credit/trang`.
- Compile PDF: `1 credit/lần`.
- AI cleanup: `1-2 credit/bài`.

Bảng giá đề xuất:

- Free: 10 trang/tháng.
- Basic: 99.000đ/tháng, 300 credit.
- Pro: 249.000đ/tháng, 1000 credit.
- Team: 599.000đ/tháng, 3000 credit.
- Enterprise: liên hệ.

Giai đoạn đầu: thanh toán thủ công và admin cộng credit.  
Giai đoạn sau: tích hợp MoMo/VNPay/Stripe.

## 📊 KPI cần theo dõi

**Product KPI**

- Số user đăng ký mới.
- Tỉ lệ user upload file đầu tiên.
- Tỉ lệ job thành công.
- Tỉ lệ tải output sau convert.
- Tỉ lệ quay lại sử dụng.
- Số trang xử lý mỗi ngày.
- Tỉ lệ chuyển từ Free sang Paid.

**Business KPI**

- MRR.
- ARPU.
- CAC.
- Churn rate.
- Gross margin.
- Trial-to-paid conversion.

**Technical KPI**

- Thời gian xử lý trung bình mỗi trang.
- Tỉ lệ OCR sai.
- Tỉ lệ compile lỗi.
- Tỉ lệ job fail và retry.
- Chi phí AI/OCR mỗi trang.
- Thời gian chờ queue trung bình.

## ⚠️ Rủi ro và giải pháp

| Rủi ro | Giải pháp |
|---|---|
| OCR công thức chưa chính xác | Tập trung dạng tài liệu phổ biến, cho phép sửa online, có high-accuracy mode, thu thập feedback để cải thiện parser/model |
| Chi phí OCR/AI cao | Credit theo độ phức tạp, phân biệt scan vs text-based, giới hạn free tier, tối ưu batch/caching |
| Compile LaTeX lỗi | Chuẩn hóa template, validate trước compile, hiển thị log dễ hiểu, hỗ trợ retry |
| Upload độc hại | Scan file, giới hạn định dạng/kích thước, sandbox compiler, giới hạn CPU/RAM/time, chặn truy cập hệ thống |
| Làm sản phẩm quá rộng | Bám roadmap theo phase, ưu tiên chứng minh core conversion trước rồi mới mở rộng |

## 🛣️ Roadmap phát triển

**Phase 0 (2-4 tuần): Research & Prototype**

- Test convert thực tế với PDF scan, PDF text-based, DOCX.
- Sinh `main.tex`, ảnh và compile PDF mẫu.
- Đánh giá độ chính xác.

**Phase 1 (6-8 tuần): MVP Core**

- Register/login, upload, job queue, convert, download ZIP.
- Admin theo dõi job và cộng credit thủ công.
- 1-2 template mặc định.

**Phase 2 (4-6 tuần): Editor & Compile**

- Monaco Editor, autosave, PDF preview, compile log, version history.

**Phase 3 (4-6 tuần): Billing**

- Plan Free/Basic/Pro, payment integration, invoice, webhook.

**Phase 4 (3-5 tuần): Admin Pro**

- Dashboard doanh thu/usage, log viewer, retry job, quản lý user/template.

**Phase 5 (6-10 tuần): Scale & Team**

- Workspace, thành viên nhóm, batch convert, priority queue, API key, enterprise features.

## 👨‍💻 Team đề xuất

Đội tối thiểu để triển khai nghiêm túc:

- 1 Backend Engineer (Java/Spring).
- 1 Frontend Engineer (React/TS).
- 1 Python/AI Engineer.
- 1 DevOps part-time.
- 1 QA part-time.
- 1 BA/Product Owner.

Nếu làm solo, nên ưu tiên:

- Prototype convert.
- Luồng Upload -> Convert -> ZIP.
- Admin tối giản + credit thủ công.

## 📁 Cấu trúc thư mục dự án

Monorepo được tổ chức theo từng service để dễ phát triển độc lập và scale theo module:

```text
LatexConverter SaaS/
├── Backend/
│   ├── pom.xml
│   ├── .env.example
│   ├── Dockerfile
│   ├── README.md
│   └── src/
│       ├── main/
│       │   ├── java/com/latexconverter/saas/backend/
│       │   │   ├── config/
│       │   │   ├── controller/
│       │   │   ├── dto/
│       │   │   ├── entity/
│       │   │   ├── enums/
│       │   │   ├── exception/
│       │   │   ├── mapper/
│       │   │   ├── repository/
│       │   │   ├── security/
│       │   │   ├── service/
│       │   │   ├── scheduler/
│       │   │   ├── event/
│       │   │   ├── utils/
│       │   │   └── LatexConverterSaaSApplication.java
│       │   └── resources/
│       │       ├── application.properties
│       │       ├── application-dev.properties
│       │       ├── application-prod.properties
│       │       ├── db/
│       │       │   └── migration/
│       │       └── templates/
│       │           └── email/
│       └── test/
│           └── java/com/latexconverter/saas/backend/
│
├── Frontend/
│   ├── package.json
│   ├── vite.config.ts
│   ├── tsconfig.json
│   ├── .env.example
│   ├── Dockerfile
│   ├── README.md
│   ├── public/
│   └── src/
│       ├── api/
│       ├── assets/
│       ├── components/
│       │   ├── common/
│       │   ├── upload/
│       │   ├── editor/
│       │   ├── billing/
│       │   └── admin/
│       ├── hooks/
│       ├── layouts/
│       ├── pages/
│       │   ├── auth/
│       │   ├── dashboard/
│       │   ├── projects/
│       │   ├── jobs/
│       │   ├── editor/
│       │   ├── billing/
│       │   ├── templates/
│       │   └── admin/
│       ├── routes/
│       ├── store/
│       ├── styles/
│       ├── types/
│       ├── utils/
│       ├── App.tsx
│       └── main.tsx
│
├── PythonService/
│   ├── app/
│   │   ├── api/
│   │   │   ├── routes/
│   │   │   └── dependencies.py
│   │   ├── core/
│   │   │   ├── config.py
│   │   │   ├── logging.py
│   │   │   └── security.py
│   │   ├── models/
│   │   ├── schemas/
│   │   ├── services/
│   │   │   ├── ocr_service.py
│   │   │   ├── pdf_parser.py
│   │   │   ├── docx_parser.py
│   │   │   ├── math_recognition.py
│   │   │   ├── image_extractor.py
│   │   │   ├── latex_renderer.py
│   │   │   └── ai_cleanup.py
│   │   ├── workers/
│   │   │   ├── conversion_worker.py
│   │   │   └── queue_consumer.py
│   │   ├── utils/
│   │   └── main.py
│   ├── tests/
│   ├── requirements.txt
│   ├── pyproject.toml
│   ├── Dockerfile
│   ├── .env.example
│   └── README.md
│
├── LatexCompiler/
│   ├── Dockerfile
│   ├── compiler.sh
│   ├── texlive.profile
│   ├── templates/
│   ├── sandbox/
│   └── README.md
│
├── Shared/
│   ├── latex-templates/
│   │   ├── exam-template/
│   │   │   ├── main.tex
│   │   │   └── style.sty
│   │   ├── book-template/
│   │   └── solution-template/
│   ├── sample-files/
│   │   ├── pdf/
│   │   ├── docx/
│   │   └── images/
│   └── schemas/
│       ├── conversion-job.schema.json
│       └── latex-output.schema.json
│
├── Infrastructure/
│   ├── docker/
│   │   ├── docker-compose.dev.yml
│   │   ├── docker-compose.prod.yml
│   │   └── docker-compose.override.yml
│   ├── nginx/
│   │   ├── nginx.conf
│   │   └── conf.d/
│   ├── database/
│   │   ├── init.sql
│   │   └── seed.sql
│   ├── minio/
│   ├── redis/
│   ├── rabbitmq/
│   └── monitoring/
│       ├── prometheus/
│       └── grafana/
│
├── Docs/
│   ├── business-analysis.md
│   ├── system-architecture.md
│   ├── api-specification.md
│   ├── database-design.md
│   ├── deployment-guide.md
│   ├── user-flow.md
│   └── roadmap.md
│
├── Scripts/
│   ├── setup-dev.sh
│   ├── run-backend.sh
│   ├── run-frontend.sh
│   ├── run-python-service.sh
│   ├── build-all.sh
│   └── clean-temp.sh
│
├── Storage/
│   ├── uploads/
│   ├── outputs/
│   ├── temp/
│   └── logs/
│
├── Tests/
│   ├── integration/
│   ├── e2e/
│   └── performance/
│
├── .github/
│   └── workflows/
│       ├── backend-ci.yml
│       ├── frontend-ci.yml
│       ├── python-service-ci.yml
│       └── deploy.yml
│
├── .gitignore
├── .env.example
├── docker-compose.yml
├── README.md
└── LICENSE
```

## ✅ Kết luận

LatexConverter SaaS có tiềm năng thương mại rõ ràng trong thị trường ngách giáo dục Toán học, với điều kiện tiên quyết là chất lượng chuyển đổi đủ tốt để người dùng chỉ cần chỉnh sửa nhỏ thay vì gõ lại toàn bộ.

Chiến lược phù hợp nhất:

- Bắt đầu bằng prototype để kiểm chứng chất lượng OCR/parsing.
- Ra MVP sớm để xác thực nhu cầu trả phí.
- Mở rộng dần sang editor, billing tự động, team workspace và enterprise.

Giá trị cốt lõi của sản phẩm nằm ở năng lực chuyển đổi tài liệu Toán sang LaTeX chính xác, ổn định và tiết kiệm thời gian thực tế cho người dùng.
