<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/header.css">
<!-- Font Awesome icons -->
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

<div class="header">
    <c:choose>
        <c:when test="${sessionScope.account.roleId == 1}">
            <c:set var="homeUrl" value="/admin/users"/>
        </c:when>

        <c:when test="${sessionScope.account.roleId == 2}">
            <c:set var="homeUrl" value="/employee/home"/>
        </c:when>

        <c:otherwise>
            <c:set var="homeUrl" value="/home"/>  <!-- roleId = 3 hoặc chưa login -->
        </c:otherwise>
    </c:choose>

    <div class="logo"
         onclick="window.location.href = '${pageContext.request.contextPath}${homeUrl}'">
        Part-time Job
    </div>


    <div class="search-box">
        <form action="${pageContext.request.contextPath}/search" method="get" class="search-box">
            <input type="text" name="keyword" placeholder="Tìm việc làm..." 
                   value="${param.keyword != null ? param.keyword : ''}">
            <button type="submit"><i class="fa fa-search"></i></button>
        </form>
    </div>

    <div class="nav-right">
        <!-- Nếu chưa đăng nhập -->
        <c:if test="${empty account}">
            <a href="${pageContext.request.contextPath}/jsp/login.jsp">
                <i class="fa-regular fa-user"></i> Login
            </a>
        </c:if>

        <c:if test="${not empty account}">
            <span>Xin chào, ${account.fullName}</span>

            <c:choose>
                <c:when test="${account.roleId == 1}">
                    <span class="role">(Admin)</span>
                    <!-- Link sang servlet JobListServlet -->
                    <a href="${pageContext.request.contextPath}/admin/jobs">
                        <i class="fa-solid fa-briefcase"></i> Danh sách Job
                    </a>
                </c:when>
                <c:when test="${account.roleId == 2}">
                    <span class="role">(Employee)</span>
                </c:when>
                <c:when test="${account.roleId == 3}">
                    <span class="role">(Applicant)</span>
                </c:when>
                <c:otherwise>
                    <span class="role">(Unknown)</span>
                </c:otherwise>
            </c:choose>

            <c:if test="${account.roleId == 3}">
                <a href="${pageContext.request.contextPath}/MyApplication">
                    <i class="fa-solid fa-file-lines"></i> My Applications
                </a>
            </c:if>

            <a href="${pageContext.request.contextPath}/Logout">
                <i class="fa-solid fa-right-from-bracket"></i> Logout
            </a>
        </c:if>
    </div>
</div>
