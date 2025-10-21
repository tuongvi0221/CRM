KỊCH BẢN MINH HỌA CHO CRM MOBILE - QUẢN LÝ QUAN HỆ KHÁCH HÀNG
1. Phân biệt các loại dữ liệu

2. Bối cảnh:
Công ty: ABC Software – chuyên cung cấp phần mềm quản lý công việc trên mobile.
Khách hàng: Anh Nguyễn Văn A – Trưởng phòng IT, Công ty TNHH XYZ (ngành sản xuất).

3. Quy trình hoạt động
3.1. Khách hàng tiếp cận
Anh A thấy quảng cáo trên Facebook về giải pháp phần mềm quản lý công việc của ABC Software.
Anh để lại thông tin qua form:
Họ tên: Nguyễn Văn A
Điện thoại: 0901234567
Email: nva@xyz.com
Công ty: Công ty TNHH XYZ
=> ghi nhận Source = Facebook.

3.2. Chuyển Data Thô → Lead
Từ khách hàng thô để lên Lead thì với điều kiện là khách hàng đã gọi điện và hỏi về sản phẩm, hoặc có nhu cầu cần công ty cung cấp sản phẩm
=> Nhân viên kiểm tra thấy thông tin hợp lệ, công ty XYZ thuộc nhóm khách hàng tiềm năng => Data Thô được chuyển thành Lead:

3.3. Chuyển đổi Lead -> Contact ( Người liên hệ)
Một Lead nên được chuyển đổi thành Contact khi thỏa một hoặc nhiều điều kiện sau:
1.  	Xác thực thông tin cá nhân
o    Họ tên, số điện thoại, email đã được kiểm chứng là có thật.
o    Không phải data rác hay thông tin không liên hệ được.
2.  	Có nhu cầu cụ thể (Qualified Lead)
o    Không chỉ “quan tâm chung chung” nữa mà đã nêu rõ cần mua gì, như thế nào, khi nào.
o    Sales đã trao đổi và xác định đây là khách hàng có tiềm năng giao dịch thật.
3.  	Có ngữ cảnh kinh doanh rõ ràng
o    Đã gắn với một công ty cụ thể (nếu khách hàng B2B).
o    Hoặc xác định là khách hàng cá nhân (B2C).

3.4. Tạo Contact & Company  (Cá nhân có thể thuộc 1 công ty hoặc không. Công ty cũng là 1 dạng khách hàng.)
Khi đã xác minh, nhân viên tạo mới:
Company: Công ty TNHH XYZ (Ngành nghề: sản xuất).
Contact: Nguyễn Văn A (Trưởng phòng IT, thuộc Công ty XYZ).


3.5. Cơ hội bán hàng (Opportunity)
Nhân viên kinh doanh tạo Opportunity:
Tên: “Triển khai phần mềm quản lý công việc cho Công ty XYZ”.
Giá trị dự kiến: 200 triệu VNĐ.
Trạng thái: Phân tích nhu cầu.


3.6. Hoạt động chăm sóc (Activity)
CRM ghi nhận các hoạt động:
Cuộc gọi: Gọi cho anh A để giới thiệu sản phẩm.
Meeting: Demo online cho phòng IT của XYZ.
Email: Gửi tài liệu báo giá tham khảo.

3.7. Báo giá & Đơn hàng
Khi cơ hội đến giai đoạn Báo giá, nhân viên tạo Quote:
Giá trị: 200 triệu VNĐ.
Trạng thái: Đã gửi.
Sau khi trao đổi và chốt giá, khách hàng đồng ý.
CRM chuyển Quote → Order:
Đơn hàng trị giá 200 triệu.
Ngày đặt: 15/10/2025.
Trạng thái: Đang triển khai.


3.8. Chăm sóc sau bán (Feedback)
Sau khi triển khai xong, ABC Software gọi điện hỏi thăm.
Anh A phản hồi trong CRM:
Rating: ⭐⭐⭐⭐⭐ (5/5).
Comment: “Phần mềm dễ dùng, hỗ trợ tốt cho việc quản lý dự án. Mong công ty bổ sung thêm tính năng báo cáo tùy biến.”


3.9. Báo cáo cho quản lý
Trong dashboard CRM:
Số Lead mới trong tháng: 50 (trong đó 20 từ Facebook).
Tỷ lệ chuyển đổi Lead → Contact: 60%.
Doanh thu từ Order: 200 triệu (từ Công ty XYZ).
Mức độ hài lòng trung bình: 4.7/5.

DATABASE
1. DATA_THO (Dữ liệu thô)
ID: khóa chính, định danh duy nhất
HOTEN: họ tên người thu thập được
DIENTHOAI: số điện thoại
EMAIL: email
DIACHI: địa chỉ (có thể chỉ cần tỉnh/thành)
SOURCE: nguồn thu thập (web, quảng cáo, sự kiện, form đăng ký...)

2. LEAD (Khách hàng tiềm năng)
ID: khóa chính
HOTEN
DIENTHOAI
EMAIL
NGAYSINH
GIOITINH
DIACHI: 
CHUCVU: chức vụ của lead
CONGTY: công ty lead đang làm việc
TINHTRANG: trạng thái chăm sóc (Mới, Chưa liên lạc, Đã liên hệ, Ngừng chăm sóc…)
MOTA: thông tin bổ sung
GIAOCHO: nhân viên phụ trách lead

3. CONTACTS (Người liên hệ)
ID: khóa chính
 HOTEN
DIENTHOAI
EMAIL
NGAYSINH
GIOITINH
DIACHI
CHUCVU: chức vụ
CONGTY: công ty đang làm việc
MOTA: ghi chú thêm
GIAOCHO: nhân viên phụ trách contact

4. CONGTY (Công ty)
ID: khóa chính
TENCONGTY: tên công ty
NGANHNGHE: lĩnh vực hoạt động
DIENTHOAI, EMAIL, DIACHI: thông tin liên hệ
TRANGTHAI: tình trạng (đang hoạt động, đã đóng cửa…)
NGAYTHANHLAP: ngày thành lập
GIAOCHO: nhân viên phụ trách công ty

5. COHOI (Cơ hội)
ID: khóa chính
TENCOHOI: tên cơ hội (ví dụ: “Triển khai CRM cho công ty A”)
CONGTY: công ty liên quan
NGUOILIENHE: người liên hệ chính
GIATRI: giá trị tiền dự kiến
BUOCBANHANG: trạng thái (Tham khảo, Phân tích nhu cầu, Báo giá, Thành công, Thất bại…)
MOTA: ghi chú thêm
GIAOCHO: nhân viên phụ trách cơ hội
NGAYTAO, NGAYCHOT: ngày mở cơ hội và ngày chốt (thành công/thất bại)

6. BAOGIA (Báo giá)
ID: khóa chính
TENBAOGIA: tên báo giá (ví dụ: “Báo giá CRM cho công ty A”)
CONGTY, NGUOILIENHE, COHOI: liên kết với công ty, contact, cơ hội
TINHTRANG: đã gửi, khách hàng đang cân nhắc, khách hàng từ chối, khách hàng chấp nhận
SANPHAM
SOLUONG
DONGIA
TONGTIEN: sản phẩm/dịch vụ trong báo giá

7. DONHANG (Đơn hàng)
ID: khóa chính
TENDONHANG: tên đơn hàng (ví dụ: “Hợp đồng triển khai CRM công ty A”)
CONGTY: công ty đặt hàng
NGUOILIENHE: người liên hệ chính
COHOI: cơ hội liên quan
BAOGIA: báo giá được chấp nhận
TINHTRANG: trạng thái đơn hàng (Đang thực hiện, Hoàn thành)
NGAYDATHANG: ngày đặt hàng
NGAYNHANHANG: ngày bàn giao/dự kiến hoàn tất
SANPHAM, SOLUONG, DONGIA, TONGTIEN: chi tiết dịch vụ trong đơn hàng
MOTA: ghi chú thêm
GIAOCHO: nhân viên phụ trách

8. HOATDONG (Hoạt động chăm sóc/tiếp xúc)
ID: khóa chính
TENHOATDONG: tên hoạt động (Gọi điện, Gặp mặt, Demo sản phẩm, Họp online…)
THOIGIANBATDAU, THOIGIANKETTHUC: thời gian thực hiện
TINHTRANG: trạng thái (Lên kế hoạch, Đã kết thúc, Hủy, Xác nhận, Tạm hoãn)
KHACHHANG: khách hàng liên quan (có thể là lead/contact/company)
NHANVIEN: nhân viên thực hiện
TOCHUC: tổ chức hoặc sự kiện liên quan (nếu có)
NGUOILIENHE, LEAD: liên kết đến người liên hệ hoặc lead cụ thể
LIENQUANTOI: liên quan tới (Cơ hội, Báo giá, Đơn hàng)
MOTA: ghi chú thêm
GIAOCHO: nhân viên phụ trách hoạt động

9. GOPY (Feedback/Ý kiến khách hàng sau bán)
ID: khóa chính
NGUOILIENHE: người đưa phản hồi
DONHANG: đơn hàng liên quan
RATING: đánh giá (ví dụ 1–5 sao)
COMMENT: nội dung góp ý/nhận xét
GIAOCHO: nhân viên phụ trách xử lý phản hồi

10. NHANVIEN (Nhân viên)
ID: khóa chính
HOTEN: họ tên nhân viên
EMAIL
DIENTHOAI
CHUCVU: chức vụ (Nhân viên kinh doanh, CSKH, Kỹ thuật, Hỗ trợ…)
BOPHAN: bộ phận (Kinh doanh, Chăm sóc khách hàng, Kỹ thuật, Marketing, Quản trị hệ thống)
TAIKHOAN, MATKHAU: thông tin đăng nhập
ROLE: quyền hệ thống (Admin, User)
TRANGTHAI: trạng thái làm việc (Active, Inactive)
NGAYVAOLAM,
NGAYNGHIVIEC: ngày vào – ngày nghỉ
MOTA: ghi chú thêm

11. SANPHAM (Sản phẩm/Dịch vụ)
ID: khóa chính
TEN: tên sản phẩm/dịch vụ (ví dụ: Quản lý công việc, Quản lý ca làm việc, Quản lý vé sự kiện)
MOTA: mô tả chi tiết sản phẩm/dịch vụ
DONGIA: đơn giá
TRANGTHAI: trạng thái (Active, Inactive)
NGAYTAO: ngày tạo bản ghi sản phẩm
NGUOITAO: nhân viên đã tạo (FK → NHANVIEN.ID)
MOTA_THEM: thông tin mở rộng khác












