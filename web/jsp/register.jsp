<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Đăng ký</title>
        <%@ include file="../include/header.jsp" %>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/register.css">
    </head>
    <body>
        <div class="register-container">
            <div class="register-box">
                <h2>Đăng ký tài khoản</h2>

                <form action="${pageContext.request.contextPath}/Register" method="post" enctype="multipart/form-data">
                    <div class="form-group">
                        <label for="fullName">Họ và tên:</label>
                        <input type="text" id="fullName" name="fullName" required>
                    </div>

                    <div class="form-group">
                        <label for="gender">Giới tính:</label>
                        <select id="gender" name="gender" required>
                            <option value="Male">Nam</option>
                            <option value="Female">Nữ</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="email">Email:</label>
                        <input type="email" id="email" name="email" required>
                    </div>

                    <div class="form-group">
                        <label for="mobile">Số điện thoại:</label>
                        <input type="text" id="mobile" name="mobile" required>
                    </div>

                    <div class="form-group">
                        <label for="password">Mật khẩu:</label>
                        <input type="password" id="password" name="password" required>
                    </div>

                    <div class="form-group">
                        <label for="avatar">Ảnh đại diện:</label>
                        <input type="file" id="avatar" name="avatar" accept="image/*">
                    </div>

                    <button type="submit" class="btn-register">Đăng ký</button>
                </form>


                <% if (request.getAttribute("error") != null) { %>
                <p class="error"><%= request.getAttribute("error") %></p>
                <% } %>

                <div class="login-link">
                    <p>Đã có tài khoản?
                        <a href="${pageContext.request.contextPath}/Login">Đăng nhập</a>
                    </p>
                </div>
            </div>
        </div>
    </body>
    <%@ include file="../include/footer.jsp" %>
</html>
