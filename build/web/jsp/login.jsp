<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Đăng nhập</title>
        <%@ include file="../include/header.jsp" %>
    </head>
    <body>
        <h2>Đăng nhập</h2>
        <form action="${pageContext.request.contextPath}/Login" method="post">
            <label>Email:</label>
            <input type="text" name="email" required><br>

            <label>Password:</label>
            <input type="password" name="password" required><br>

            <button type="submit">Đăng nhập</button>
        </form>

        <% if (request.getAttribute("error") != null) { %>
        <p style="color:red"><%= request.getAttribute("error") %></p>
        <% } %>
        <p>Chưa có tài khoản? 
            <a href="${pageContext.request.contextPath}/Register">Đăng ký ngay</a>
        </p>
            <%@ include file="../include/footer.jsp" %>
    </body>
</html>
