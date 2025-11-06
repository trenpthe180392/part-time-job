<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!-- Link CSS -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/header.css">
<!-- Font Awesome icons -->
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

<div class="header">
    <!-- Logo -->
    <div class="logo" onclick="window.location.href = '${pageContext.request.contextPath}/home'">
        Part-time Job
    </div>

    <div class="search-box">
        <form action="${pageContext.request.contextPath}/search" method="get" class="search-box">
            <input type="text" name="keyword" placeholder="Tìm việc làm..." 
                   value="${param.keyword != null ? param.keyword : ''}">
            <button type="submit"><i class="fa fa-search"></i></button>
        </form>
    </div>

    <!-- Menu bên phải -->
    <div class="nav-right">
        <a href="#"><i class="fa-solid fa-briefcase"></i> Employee</a>

        <!-- Nếu chưa đăng nhập -->
        <c:if test="${empty account}">
            <a href="${pageContext.request.contextPath}/jsp/login.jsp">
                <i class="fa-regular fa-user"></i> Login
            </a>
        </c:if>

        <!-- Nếu đã đăng nhập -->
        <c:if test="${not empty account}">
            <span>Xin chào, ${account.fullName}</span>

            <!-- Link đến trang xem đơn ứng tuyển -->
            <a href="${pageContext.request.contextPath}/MyApplication">
                <i class="fa-solid fa-file-lines"></i> My Applications
            </a>
            <a href="${pageContext.request.contextPath}/Logout">
                <i class="fa-solid fa-right-from-bracket"></i> Logout
            </a>
        </c:if>
    </div>
</div>
