<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.User" %>
<%
    // Kiểm tra login
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    String postId = request.getParameter("postid");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Ứng tuyển công việc</title>
    <link rel="stylesheet" href="css/application.css">
</head>
<body>
<div class="apply-container">
    <h2>Ứng tuyển công việc</h2>

    <form action="apply" method="post" enctype="multipart/form-data">
        <input type="hidden" name="postid" value="<%= postId %>">
        <input type="hidden" name="userid" value="<%= user.getId() %>">

        <label>CV (file PDF hoặc DOCX):</label>
        <input type="file" name="cv_file" accept=".pdf,.doc,.docx" required>

        <label>Tin nhắn gửi nhà tuyển dụng:</label>
        <textarea name="message" rows="5" placeholder="Viết vài dòng giới thiệu bản thân..." required></textarea>

        <label>Ngày phỏng vấn (nếu có):</label>
        <input type="date" name="interview_date">

        <button type="submit">Gửi ứng tuyển</button>
    </form>
</div>
</body>
</html>
