# So sánh HQL và Native Query
| Tiêu chí | HQL                                                         | Native Query                                |
| :--- |:------------------------------------------------------------|:--------------------------------------------|
| **Đối tượng** | Làm việc với **Entity, thuộc tính** (tên Java class, field) | Làm việc với **bảng, cột** (tên DB)         |
| **Phụ thuộc DB** | Không - Hibernate sinh SQL đúng dialect                     | Có - câu lệnh phụ thuộc cụ thể từng loại DB |
| **Đổi tên cột DB** |  Không ảnh hưởng (dùng tên field trong Java)                |  Code bị lỗi vì tham chiếu tên cột cũ       |
| **SQL Injection** | An toàn hơn (hỗ trợ named parameter)                        | Dễ bị nếu ghép chuỗi                        |
| **Kiểm tra lỗi** | Khi khởi tạo SessionFactory (parse HQL)                     | Khi runtime                                 |

# Tại sao HQL an toàn hơn khi DB thay đổi?
## Ví dụ: DB đổi tên cột expiry_date → expiration_date
- Native Query: SELECT * FROM medicines WHERE expiry_date < NOW() → LỖI NGAY khi chạy
- HQL: FROM Medicine m WHERE m.expiryDate < :today → Vẫn chạy tốt, chỉ cần @Column(name = "expiration_date") trong Entity