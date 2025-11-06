<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Đơn ứng tuyển của tôi</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/myApplications.css">
    </head>
    <body>
        <%@ include file="../include/header.jsp" %>

        <div class="container">
            <h2>Danh sách đơn ứng tuyển của bạn</h2>

            <c:if test="${empty applications}">
                <p>Bạn chưa nộp đơn ứng tuyển nào.</p>
            </c:if>

            <c:forEach var="a" items="${applications}">
                <div class="application-card">
                    <h3>Đơn #${a.id}</h3>
                    <p><strong>Ngày nộp:</strong> ${a.appliedDate}</p>
                    <p><strong>Trạng thái:</strong> ${a.status}</p>
                    <p><strong>CV:</strong> ${a.cvFile}</p>
                    <p><strong>Tin tuyển dụng ID:</strong> ${a.postId}</p>

                    <form action="MyApplication" method="post" enctype="multipart/form-data" class="actions">
                        <input type="hidden" name="id" value="${a.id}">

                        <label>Trạng thái:</label>
                        <input type="text" name="status" value="${a.status}" required>

                        <label>CV hiện tại:</label>
                        <a href="${pageContext.request.contextPath}/uploads/${a.cvFile}" target="_blank">${a.cvFile}</a>

                        <label>Tải CV mới (nếu muốn thay):</label>
                        <input type="file" name="cvFile">

                        <label>Tin nhắn:</label>
                        <textarea name="message" rows="3">${a.message}</textarea>

                        <label>Ngày phỏng vấn:</label>
                        <input type="date" name="interviewDate"
                               value="${a.interviewDate != null ? a.interviewDate : ''}">

                        <div class="buttons">
                            <button type="submit" name="action" value="update">Cập nhật</button>
                            <button type="submit" name="action" value="delete" class="delete">Xóa</button>
                        </div>
                    </form>

                </div>
            </c:forEach>
        </div>

        <%@ include file="../include/footer.jsp" %>
    </body>
</html>
