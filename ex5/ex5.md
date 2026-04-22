Phần 1 – Kịch bản lỗi và cách khắc phục
Lỗi thường gặp:

Khi bạn truy cập vào danh sách chi tiết thuốc (ví dụ: prescription.getMedicines()) sau khi Session đã đóng, Hibernate sẽ ném LazyInitializationException.

Nguyên nhân: Quan hệ thường được đánh dấu FetchType.LAZY. Khi session đã đóng, Hibernate không thể truy vấn thêm dữ liệu liên quan.

Cách khắc phục:

Mở rộng phạm vi session: Dùng Open Session in View (Spring có filter để giữ session mở đến khi view render xong).

Thay đổi FetchType: Nếu dữ liệu luôn cần thiết, có thể dùng FetchType.EAGER. Tuy nhiên, điều này dễ gây nặng hệ thống.

Dùng JOIN FETCH trong HQL: Khi truy vấn, viết SELECT p FROM Prescription p JOIN FETCH p.medicines để lấy luôn dữ liệu liên quan.

Service Layer xử lý trước: Truy vấn đầy đủ dữ liệu trong service, sau đó trả về DTO cho controller/view.