<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Sửa Job</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/job-create.css">
    </head>
    <body>

        <%@ include file="../../include/header.jsp" %>

        <div class="container">
            <h2>Sửa Job</h2>

            <c:if test="${not empty error}">
                <p style="color:red;">${error}</p>
            </c:if>

            <form action="${pageContext.request.contextPath}/admin/job-edit" method="post">
                <!-- ẩn id để gửi lên servlet -->
                <input type="hidden" name="id" value="${job.id}">

                <p>
                    <label>Tiêu đề:</label><br>
                    <input type="text" name="title" value="${job.title}" required>
                </p>
                <p>
                    <label>Mô tả:</label><br>
                    <textarea name="description" rows="4">${job.description}</textarea>
                </p>
                <p>
                    <label>Yêu cầu:</label><br>
                    <textarea name="requirements" rows="4">${job.requirements}</textarea>
                </p>
                <p>
                    <label>Địa điểm:</label><br>
                    <input type="text" name="location" value="${job.location}">
                </p>
                <p>
                    <label>Danh mục:</label><br>
                    <select name="job_categoryid" required>
                        <c:forEach var="cat" items="${categories}">
                            <option value="${cat.id}" ${cat.id == job.jobCategory.id ? "selected" : ""}>${cat.name}</option>
                        </c:forEach>
                    </select>
                </p>
                <p>
                    <label>Lương:</label><br>
                    <input type="number" step="1" name="salary" value="${job.salary.intValue()}" required>
                </p>
                <p>
                    <label>Giờ làm việc:</label><br>
                    <input type="text" name="workingHours" value="${job.workingHours}" required>
                </p>
                <p>
                    <button type="submit">Cập nhật Job</button>
                    <a href="${pageContext.request.contextPath}/admin/jobs">
                        <button type="button">Hủy</button>
                    </a>
                </p>
            </form>
        </div>

        <%@ include file="../../include/footer.jsp" %>
    </body>
</html>
