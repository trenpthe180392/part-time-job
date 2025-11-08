<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chi tiết người dùng</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/user-detail.css">
</head>
<body>

    <%@ include file="../../include/header.jsp" %>

    <div class="container">
    <h2>Thông tin người dùng</h2>

    <div class="user-card">
        <c:if test="${not empty user.avatar}">
            <img src="${pageContext.request.contextPath}/uploads/${user.avatar}" alt="Avatar" class="avatar">
        </c:if>

        <div class="user-info">
            <p><strong>ID:</strong> <c:out value="${user.id}"/></p>
            <p><strong>Họ và tên:</strong> <c:out value="${user.fullName}"/></p>
            <p><strong>Giới tính:</strong> <c:out value="${user.gender}"/></p>
            <p><strong>Email:</strong> <c:out value="${user.email}"/></p>
            <p><strong>Điện thoại:</strong> <c:out value="${user.mobile}"/></p>
            <p><strong>Mật khẩu:</strong> *******</p>
            <p><strong>Ngày tạo:</strong> <c:out value="${user.createdAt}"/></p>
            <p><strong>Role ID:</strong> <c:out value="${user.roleId}"/></p>
            <p><strong>Job ID:</strong> <c:out value="${user.jobId}"/></p>
        </div>
    </div>
</div>

    <%@ include file="../../include/footer.jsp" %>
</body>
</html>
