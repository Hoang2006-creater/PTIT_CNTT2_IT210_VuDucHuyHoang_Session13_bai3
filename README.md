Thiếu CascadeType.ALL gây lỗi TransientObjectException  
Khi bạn gọi session.save(prescription), Hibernate chỉ lưu đối tượng Prescription. Các PrescriptionDetail bên trong vẫn là transient (chưa được quản lý). Nếu không có cascade, Hibernate không tự động lưu chúng, dẫn đến lỗi vì có tham chiếu đến đối tượng chưa được lưu.
Thêm cascade = CascadeType.ALL sẽ khiến Hibernate tự động lưu, cập nhật, hoặc xóa các entity con khi thao tác trên entity cha.

Tại sao nên dùng FetchType.LAZY cho danh sách chi tiết thuốc?  
Nếu để EAGER, mỗi lần load một đơn thuốc, Hibernate sẽ ngay lập tức truy vấn toàn bộ chi tiết. Với dữ liệu lớn, điều này gây lãng phí. LAZY giúp chỉ load chi tiết khi thực sự cần, tối ưu hiệu năng.