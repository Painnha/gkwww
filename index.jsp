<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<body>
<h2>Quản lý Căn hộ</h2>

<form action="canho" method="get">
    <input type="hidden" name="action" value="search">
    Tên: <input type="text" name="name"> <button type="submit">Tìm kiếm</button>
</form>

<form action="canho" method="get">
    <input type="hidden" name="action" value="byToa">
    Tòa nhà:
    <select name="matoa">
        <c:forEach var="t" items="${listToa}">
            <option value="${t.maToa}">${t.tenToa}</option>
        </c:forEach>
    </select>
    <button type="submit">Lọc</button>
</form>

<table border="1" style="width: 100%; margin-top: 10px">
    <tr>
        <th>Mã</th> <th>Tên</th> <th>Giá</th> <th>Diện tích</th> <th>Thao tác</th>
    </tr>
    <c:forEach var="c" items="${list}">
        <tr>
            <td>${c.maCanHo}</td>
            <td>${c.tenCanHo}</td>
            <td>${c.giaThue}</td>
            <td>${c.dienTich}</td>
            <td>
                <a href="canho?action=detail&id=${c.maCanHo}">Chi tiết</a> |
                <a href="canho?action=edit&id=${c.maCanHo}">Sửa</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>