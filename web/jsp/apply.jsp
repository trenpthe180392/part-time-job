<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Ứng tuyển công việc</title>
        <%@ include file="../include/header.jsp" %>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/apply.css">
    </head>
    <body>
        <div class="apply-container">
            <h2>Ứng tuyển công việc</h2>
            <c:if test="${not empty success}">
                <p class="success-message">${success}</p>
            </c:if>

            <c:if test="${not empty error}">
                <p class="error-message">${error}</p>
            </c:if>

            <form action="${pageContext.request.contextPath}/apply" method="post" enctype="multipart/form-data">
                <input type="hidden" name="postid" value="${param.id}">

                <div class="form-group">
                    <label for="cv_file">Tải CV của bạn (PDF/DOC):</label>
                    <input type="file" id="cv_file" name="cv_file" required>
                </div>

                <div class="form-group">
                    <label for="message">Lời nhắn đến nhà tuyển dụng:</label>
                    <textarea id="message" name="message" rows="4" placeholder="Nhập lời nhắn..."></textarea>
                </div>

                <div class="form-group">
                    <label for="interview_date">Ngày mong muốn phỏng vấn (không bắt buộc):</label>
                    <input type="date" id="interview_date" name="interview_date">
                </div>

                <button type="submit" class="btn-apply">Gửi ứng tuyển</button>
            </form>
        </div>
        <%@ include file="../include/footer.jsp" %>
    </body>
</html>
