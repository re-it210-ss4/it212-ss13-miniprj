# Nhật Ký Prompt (Prompt Engineering Diary) - Dự Án TechNova Smart E-Shop

Tài liệu này ghi lại toàn bộ chuỗi Prompt được thiết kế chuyên nghiệp trong quá trình đóng vai Senior Business Analyst và Tech Lead để phân tích nghiệp vụ, thiết kế hệ thống, và lập trình mã nguồn hệ thống Spring Boot cho cửa hàng bán lẻ điện tử TechNova.

---

## PHẦN 1: PHÂN TÍCH NGHIỆP VỤ & THIẾT KẾ HỆ THỐNG (BUSINESS ANALYSIS)

### Prompt 1: Khởi Tạo Vai Trò và Phân Tích Nghiệp Vụ Thô (Requirements Elicitation)
* **Bối cảnh:** Bắt đầu phân tích từ ghi chép cuộc họp thô của Giám đốc TechNova.
* **Mục tiêu:** Bóc tách các Actors, Functional Requirements (FR), và Non-Functional Requirements (NFR).
* **Prompt:**
```text
Đóng vai là một Senior Business Analyst (BA) chuyên nghiệp trong lĩnh vực Phát triển Hệ thống Web Thương mại điện tử. 
Tôi có một bản ghi chép yêu cầu thô từ buổi họp với Giám đốc Công ty Bán lẻ thiết bị điện tử "TechNova" như sau:

"Tôi muốn một cái hệ thống web để bán hàng. Khách hàng có thể lên đó xem điện thoại, laptop, bỏ vào giỏ hàng rồi thanh toán. Cơ mà trước khi mua họ phải đăng ký tài khoản và đăng nhập nhé. Hệ thống phải bảo mật, không được để lộ thông tin khách.
Về phần nhân viên của tôi, họ cần một trang quản trị (Admin). Trong đó, nhân viên kho thì chỉ được thêm, sửa, xóa sản phẩm. Còn quản lý (Manager) thì được xem thống kê doanh thu và cấp quyền cho nhân viên khác. Khách hàng tuyệt đối không được mò vào trang của Admin. Hệ thống sau này dự kiến có hàng chục ngàn người truy cập cùng lúc nên API phải chạy nhanh, cơ sở dữ liệu không được sập."

Hãy thực hiện phân tích nghiệp vụ kỹ lưỡng và bóc tách các thông tin sau:
1. Xác định và mô tả chi tiết các tác nhân (Actors) tham gia vào hệ thống.
2. Liệt kê danh sách các Yêu cầu chức năng (Functional Requirements - FR) tương ứng với từng tác nhân và các phân hệ.
3. Liệt kê danh sách các Yêu cầu phi chức năng (Non-functional Requirements - NFR) bao gồm: Hiệu năng, Bảo mật, Độ tin cậy và Tính toàn vẹn của dữ liệu.

Yêu cầu trình bày khoa học, rõ ràng và sử dụng thuật ngữ chuyên ngành công nghệ thông tin.
```

---

### Prompt 2: Thiết Kế Sơ Đồ Hệ Thống Bằng Mã Mermaid (UML Design)
* **Bối cảnh:** Cần trực quan hóa các yêu cầu chức năng thành sơ đồ Use Case và sơ đồ thực thể ERD.
* **Mục tiêu:** Tạo mã code Mermaid chuẩn cho Use Case và ERD (bao gồm Users, Roles, Products, Orders, Order_Items).
* **Prompt:**
```text
Dựa trên kết quả bóc tách yêu cầu chức năng và các tác nhân ở trên, hãy đóng vai là một Technical Architect:
1. Hãy tạo mã code Mermaid.js để vẽ Sơ đồ Use Case (Use Case Diagram) tổng thể cho hệ thống TechNova Smart E-Shop. Hãy thể hiện rõ phân hệ cho Customer, Warehouse Staff và Manager, và các mối liên kết include/extend tương ứng (ví dụ: đặt hàng, thanh toán, quản lý kho yêu cầu đăng nhập trước).
2. Hãy tạo mã code Mermaid.js để vẽ Sơ đồ Thực thể liên kết Cơ sở dữ liệu (ERD). Bảng thiết kế cần bao gồm các bảng cốt lõi: USERS, ROLES, USER_ROLES (bảng trung gian cho quan hệ N-N), PRODUCTS, ORDERS, và ORDER_ITEMS. Hãy xác định rõ:
   - Các trường thuộc tính, Khóa chính (PK), Khóa ngoại (FK) cho từng bảng.
   - Các mối quan hệ 1-N, N-N giữa các thực thể dữ liệu.
   - Chú thích rõ ràng các ràng buộc nghiệp vụ (ví dụ: status của đơn hàng gồm PENDING, COMPLETED, CANCELLED).
   
Chỉ trả về mã Mermaid.js, không thêm giải thích dài dòng.
```

---

### Prompt 3: Tổng Hợp Tài Liệu Đặc Tả SRS Chuẩn IEEE (SRS Creation)
* **Bối cảnh:** Kết hợp phân tích nghiệp vụ và sơ đồ thiết kế vào một tài liệu SRS chính thức.
* **Mục tiêu:** Tạo tài liệu đặc tả chuẩn IEEE Std 830-1998 bằng tiếng Việt, có chèn hình ảnh sơ đồ trực quan.
* **Prompt:**
```text
Hãy tổng hợp toàn bộ các kết quả phân tích nghiệp vụ, bảng phân quyền RBAC và mã sơ đồ Mermaid phía trên thành một tài liệu Đặc tả Yêu cầu Phần mềm (SRS - Software Requirements Specification) hoàn chỉnh và chuyên nghiệp theo chuẩn IEEE Std 830-1998. 
Tài liệu cần có các mục lớn sau:
1. GIỚI THIỆU TỔNG QUAN (Mục tiêu tài liệu, Phạm vi dự án).
2. MÔ TẢ TỔNG QUAN HỆ THỐNG (Actors, Bảng phân quyền RBAC cụ thể cho các API endpoint).
3. DANH SÁCH USER STORIES CHI TIẾT (Chia theo từng tác nhân Customer, Warehouse Staff, Manager).
4. YÊU CẦU PHI CHỨC NĂNG (Hiệu năng & Khả năng chịu tải, Bảo mật thông tin, Tính toàn vẹn của dữ liệu).
5. SƠ ĐỒ THIẾT KẾ HỆ THỐNG (Chỉ rõ vị trí chèn hình ảnh Sơ đồ Use Case và Sơ đồ ERD đã vẽ ở bước trước).

Yêu cầu: Viết hoàn toàn bằng Tiếng Việt, văn phong kỹ thuật nghiêm túc, ngắn gọn, súc tích. Không bao gồm các lời dẫn thoại giao tiếp của AI.
```

---

## PHẦN 2: PHÁT TRIỂN BACKEND API BẰNG SPRING BOOT (AI-ASSISTED CODING)

### Prompt 4: Khởi Tạo Cơ Sở Dữ Liệu và Thực Thể JPA Tối Ưu N+1 Query
* **Bối cảnh:** Tạo các JPA Entities tương ứng với thiết kế ERD, áp dụng tối ưu hiệu năng.
* **Mục tiêu:** Sinh mã các Class Entity (User, Role, Product, Order, OrderItem) sử dụng FetchType.LAZY. Viết Repository sử dụng @EntityGraph để giải quyết triệt để N+1 Query.
* **Prompt:**
```text
Hãy đóng vai là một Java Tech Lead. Hãy sinh mã các class Entity JPA cho dự án Spring Boot 3.x kết nối MySQL tương ứng với sơ đồ ERD ở trên:
- Các Entity: User, Role, Product, Order, OrderItem.
- Ràng buộc nghiệp vụ: 
  + Mối quan hệ giữa User và Role là Many-to-Many (thông qua bảng trung gian user_roles).
  + Mối quan hệ giữa Order và OrderItem là One-to-Many.
  + Mối quan hệ giữa OrderItem và Product là Many-to-One.
- YÊU CẦU BẮT BUỘC VỀ HIỆU NĂNG (Tránh lỗi N+1 Query):
  1. Tất cả các mối quan hệ collection hoặc to-one đều phải được khai báo tường minh là FetchType.LAZY.
  2. Hãy viết các interface Spring Data JPA Repository tương ứng (UserRepository, OrderRepository...).
  3. Áp dụng annotation `@EntityGraph` trong Repository để load các lazy relationship trong một câu lệnh SELECT duy nhất khi cần thiết:
     - UserRepository: load User kèm theo tập hợp Roles bằng `@EntityGraph`.
     - OrderRepository: load Order kèm theo danh sách OrderItems và thông tin Product của từng item bằng `@EntityGraph` (nạp liên hoàn qua nested attribute path).
     
Hãy viết code sạch, sử dụng Lombok (@Data, @NoArgsConstructor, @AllArgsConstructor...) và ghi chú rõ ràng cách xử lý N+1.
```

---

### Prompt 5: Thiết Kế Bộ Cấu Hình Bảo Mật Spring Security 6 và JWT
* **Bối cảnh:** Bảo mật hệ thống và triển khai cơ chế Phân quyền (RBAC) theo mô tả khách hàng.
* **Mục tiêu:** Sinh JwtTokenProvider, JwtAuthenticationFilter, SecurityConfig (Spring Security 6). Hiện thực hóa phân quyền endpoint công khai, nhân viên, và quản lý. Cấu hình lỗi 401/403 định dạng JSON.
* **Prompt:**
```text
Hãy viết cấu hình bảo mật bằng Spring Security 6 và JWT cho dự án TechNova. Yêu cầu chi tiết:
1. Viết class JwtTokenProvider để sinh token, trích xuất username/roles từ token, và kiểm tra tính hợp lệ của token.
2. Viết class JwtAuthenticationFilter để lọc và thiết lập Authentication vào SecurityContext từ JWT gửi kèm trong header Authorization.
3. Viết class SecurityConfig cấu hình Filter Chain:
   - Các API /api/v1/public/**: Cho phép truy cập tự do (Xem sản phẩm, Đăng nhập, Đăng ký).
   - Các API /api/v1/admin/products/**: Yêu cầu quyền STAFF hoặc MANAGER.
   - Các API /api/v1/admin/users/** và /api/v1/admin/revenue/**: Chỉ dành riêng cho quyền MANAGER.
   - Cấu hình Stateless Session Management và PasswordEncoder dùng BCrypt.
4. XỬ LÝ LỖI BẢO MẬT (JSON format):
   - Tạo CustomAuthenticationEntryPoint để xử lý lỗi 401 Unauthorized khi token sai hoặc thiếu, trả về JSON dạng: 
     `{"status": 401, "error": "Unauthorized", "message": "Thông tin xác thực không chính xác hoặc không được cung cấp."}`
   - Tạo CustomAccessDeniedHandler để xử lý lỗi 403 Forbidden khi người dùng không đủ quyền truy cập (ví dụ Customer truy cập trang Admin), trả về JSON dạng:
     `{"status": 403, "error": "Forbidden", "message": "Bạn không có quyền truy cập tài nguyên này."}`

Hãy cung cấp mã nguồn hoàn chỉnh, cấu trúc logic mạch lạc, sử dụng các thư viện JJWT mới nhất (phiên bản 0.11.x hoặc 0.12.x).
```

---

### Prompt 6: Lập Trình Business Logic Với Data Validation & Global Exception Handler
* **Bối cảnh:** Xây dựng luồng xử lý API hoàn chỉnh từ Controller -> Service -> Repository.
* **Mục tiêu:** Sinh mã Controller, Service, DTO có Data Validation (Product không trống tên, giá > 0; OrderItem số lượng > 0). Xây dựng GlobalExceptionHandler bắt lỗi validation và các exception tùy biến trả về lỗi 400 JSON.
* **Prompt:**
```text
Hãy sinh mã nguồn cho các phân hệ nghiệp vụ chính của TechNova bao gồm:
1. AuthController & AuthService: Quản lý đăng ký (Customer mặc định) và đăng nhập trả về JWT Token cùng thông tin người dùng.
2. AdminProductController, ProductService & ProductDTO:
   - Cho phép nhân viên/quản lý thêm, sửa, xóa sản phẩm.
   - DTO có áp dụng Data Validation: Tên sản phẩm `@NotBlank`, Mô tả `@Size`, Giá `@DecimalMin("0.01")`, Số lượng tồn kho `@Min(0)`.
3. OrderController, OrderService, OrderRequestDTO, OrderResponseDTO:
   - Cho phép khách hàng checkout đặt hàng. Hệ thống cần tự động tính tổng tiền từ giá hiện tại của sản phẩm trong DB, kiểm tra số lượng tồn kho (trừ kho tương ứng) và lưu thông tin chi tiết đơn hàng (OrderItem).
   - Áp dụng `@Transactional` để đảm bảo an toàn dữ liệu.
4. AdminRevenueController & RevenueService: Cho phép quản lý thống kê tổng doanh thu và danh sách đơn hàng để kiểm tra doanh số.
5. GlobalExceptionHandler:
   - Sử dụng `@RestControllerAdvice` để bắt các lỗi Validation (`MethodArgumentNotValidException`), trả về JSON chi tiết chứa danh sách các trường lỗi kèm thông điệp.
   - Bắt các lỗi nghiệp vụ tùy biến (như hết hàng, không tìm thấy sản phẩm, trùng tài khoản) và định dạng kết quả trả về mã lỗi thích hợp (Bad Request 400, Not Found 404) dưới cấu trúc JSON chuẩn.
   
Yêu cầu mã nguồn viết theo cấu trúc Layered Architecture (MVC) sạch đẹp, chuẩn chỉ, đầy đủ chú thích JavaDoc.
```
