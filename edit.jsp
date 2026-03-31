<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<body>
<h2>Chỉnh sửa căn hộ</h2>
<form action="canho" method="post">
    Mã CH (không sửa): <input type="text" name="id" value="${canho.maCanHo}" readonly><br>
    Tên: <input type="text" name="ten" value="${canho.tenCanHo}"><br>
    Giá: <input type="number" name="gia" value="${canho.giaThue}"><br>
    Diện tích: <input type="number" name="dientich" value="${canho.dienTich}"><br>
    Hình ảnh: <input type="text" name="hinh" value="${canho.hinhAnh}"><br>
    Mã tòa: <input type="text" name="matoa" value="${canho.maToa}"><br>
    <button type="submit">Lưu thay đổi</button>
</form>
<a href="canho?action=list">Hủy</a>
</body>
</html>