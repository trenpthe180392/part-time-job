<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Đăng ký</title>
    <%@ include file="../include/header.jsp" %>
</head>
<body>
    <h2>Đăng ký</h2>
    <form action="${pageContext.request.contextPath}/Register" method="post">
        <label>Họ và tên:</label>
        <input type="text" name="fullName" required><br>

        <label>Giới tính:</label>
        <select name="gender" required>
            <option value="Male">Nam</option>
            <option value="Female">Nữ</option>
        </select><br>

        <label>Email:</label>
        <input type="email" name="email" required><br>

        <label>Số điện thoại:</label>
        <input type="text" name="mobile" required><br>

        <label>Mật khẩu:</label>
        <input type="password" name="password" required><br>

        <button type="submit">Đăng ký</button>
    </form>

    <% if (request.getAttribute("error") != null) { %>
        <p style="color:red"><%= request.getAttribute("error") %></p>
    <% } %>
</body>
<%@ include file="../include/footer.jsp" %>
</html>
