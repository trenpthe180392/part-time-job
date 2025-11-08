<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Danh sách Job</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/job-list.css">
</head>
<body>

<%@ include file="../../include/header.jsp" %>

<div class="container">
    <h2>Danh sách Job</h2>

    <a href="${pageContext.request.contextPath}/admin/job-create">
        <button>Tạo Job mới</button>
    </a>

    <table border="1" cellspacing="0" cellpadding="8">
        <thead>
            <tr>
                <th>Tiêu đề</th>
                <th>Danh mục</th>
                <th>Địa điểm</th>
                <th>Working Hour</th>   <!-- thêm -->
                <th>Ngày tạo</th>
                <th>Hành động</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="job" items="${jobs}">
                <tr>
                    <!-- BỎ ID -->
                    <td>${job.title}</td>
                    <td>${job.jobCategory.name}</td>
                    <td>${job.location}</td>

                    <!-- THÊM WORKING HOUR -->
                    <td>${job.workingHours}</td>

                    <td>${job.createdAt}</td>
                    <td>
                        <a href="${pageContext.request.contextPath}/admin/job-edit?id=${job.id}">Sửa</a> |
                        <a href="${pageContext.request.contextPath}/admin/job-delete?id=${job.id}" 
                           onclick="return confirm('Bạn có chắc muốn xóa Job này?');">Xóa</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

<%@ include file="../../include/footer.jsp" %>
</body>
</html>
