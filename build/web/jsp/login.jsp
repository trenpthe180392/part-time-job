<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Đăng nhập</title>
        <%@ include file="../include/header.jsp" %>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
    </head>
    <body>
        <div class="login-container">
            <div class="login-box">

                <!-- Cột trái: Form -->
                <div class="login-form">
                    <div class="icon-user">
                        <img src="${pageContext.request.contextPath}/img/user-icon.svg" alt="user">
                    </div>

                    <!-- Form đăng nhập -->
                    <form action="${pageContext.request.contextPath}/Login" method="post">
                        <label for="email">Tài khoản</label>
                        <div class="input-box">
                            <span class="icon">
                                <img src="${pageContext.request.contextPath}/img/user-black.svg" alt="">
                            </span>
                            <input type="text" id="email" name="email" placeholder="Nhập tài khoản" required>
                        </div>

                        <label for="password">Mật khẩu</label>
                        <div class="input-box">
                            <span class="icon">
                                <img src="${pageContext.request.contextPath}/img/lock.svg" alt="">
                            </span>
                            <input type="password" id="password" name="password" placeholder="Nhập mật khẩu" required>
                        </div>

                        <button type="submit" class="btn-login">Đăng nhập</button>
                    </form>
                    <c:if test="${not empty error}">
                        <div class="error-message" style="color:red; margin-bottom:10px;">
                            ${error}
                        </div>
                    </c:if>
                    <!-- Quên mật khẩu & đăng ký nằm ngoài form -->
                    <div class="extra-links">
                        <div class="forgot">
                            <a href="#">Quên mật khẩu?</a>
                        </div>

                        <div class="register">
                            <p>Chưa có tài khoản?
                                <a href="${pageContext.request.contextPath}/Register">Đăng ký ngay</a>
                            </p>
                        </div>
                    </div>
                </div>

                <!-- Cột phải: Ảnh -->
                <div class="login-image">
                    <img src="${pageContext.request.contextPath}/img/pool.jpg" alt="image">
                </div>


            </div>
        </div>

        <%@ include file="../include/footer.jsp" %>
    </body>
</html>
