<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
  <title>Chi tiết</title>
</head>
<body>

<h2>Chi tiết căn hộ</h2>

<p>Mã: ${canho.maCanHo}</p>
<p>Tên: ${canho.tenCanHo}</p>
<p>Giá: ${canho.giaThue}</p>
<p>Diện tích: ${canho.dienTich}</p>
<p>Hình: ${canho.hinhAnh}</p>
<p>Mã tòa: ${canho.maToa}</p>

<a href="canho?action=list">Quay lại</a>

</body>
</html>