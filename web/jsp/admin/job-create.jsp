<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Tạo Job mới</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/job-create.css">
    </head>
    <body>

        <%@ include file="../../include/header.jsp" %>

        <div class="container">
            <h2>Tạo Job mới</h2>

            <c:if test="${not empty error}">
                <p style="color:red;">${error}</p>
            </c:if>

            <form action="${pageContext.request.contextPath}/admin/job-create" method="post">
                <p>
                    <label>Tiêu đề:</label><br>
                    <input type="text" name="title" required>
                </p>
                <p>
                    <label>Mô tả:</label><br>
                    <textarea name="description" rows="4"></textarea>
                </p>
                <p>
                    <label>Yêu cầu:</label><br>
                    <textarea name="requirements" rows="4"></textarea>
                </p>
                <p>
                    <label>Địa điểm:</label><br>
                    <input type="text" name="location">
                </p>
                <p>
                    <label>Danh mục:</label><br>
                    <select name="job_categoryid" required>
                        <option value="">-- Chọn danh mục --</option>
                        <c:forEach var="cat" items="${categories}">
                            <option value="${cat.id}">${cat.name}</option>
                        </c:forEach>
                    </select>
                </p>
                <p>
                    <label>Lương:</label><br>
                    <input type="number" step="0.01" name="salary" required>
                </p>

                <p>
                    <label>Giờ làm việc:</label><br>
                    <input type="text" name="workingHours" required>
                </p>
                <p>
                    <button type="submit">Tạo Job</button>
                </p>
            </form>
        </div>

        <%@ include file="../../include/footer.jsp" %>
    </body>
</html>
