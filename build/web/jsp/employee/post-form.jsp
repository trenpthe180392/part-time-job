<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Post, model.Job, model.JobCategory" %>
<%@ page import="java.util.List" %>

<%
    Post post = (Post) request.getAttribute("post"); // null nếu tạo mới
    List<Job> jobs = (List<Job>) request.getAttribute("jobs"); 
    List<JobCategory> categories = (List<JobCategory>) request.getAttribute("categories"); 
%>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <%@ include file="../../include/header.jsp" %>
    <title><%= (post != null ? "Chỉnh sửa" : "Tạo mới") %> bài đăng</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/post-form.css">
</head>
<body>
<div class="container">
    <h2><%= (post != null ? "Chỉnh sửa" : "Tạo mới") %> bài đăng</h2>
    <div class="post-form-container">
        <form action="<%= request.getContextPath() %>/employee/post-manage" method="post" enctype="multipart/form-data">
            <% if (post != null) { %>
                <input type="hidden" name="id" value="<%= post.getId() %>">
            <% } %>

            <label>Thumbnail:</label>
            <% if (post != null && post.getThumbnail() != null && !post.getThumbnail().isEmpty()) { %>
                <div>
                    <img src="<%= request.getContextPath() + "/" + post.getThumbnail() %>" style="width:100px;"/>
                </div>
            <% } %>
            <input type="file" name="thumbnailFile" accept="image/*">

            <label>Mô tả:</label>
            <textarea name="description" rows="5" required><%= post != null ? post.getDescription() : "" %></textarea>

            <label>Trạng thái:</label>
            <select name="status">
                <option value="Open" <%= (post != null && "Open".equals(post.getStatus()) ? "selected" : "") %>>Open</option>
                <option value="Closed" <%= (post != null && "Closed".equals(post.getStatus()) ? "selected" : "") %>>Closed</option>
            </select>

            <label>Chọn Job:</label>
            <select name="jobId">
                <% for (Job job : jobs) { %>
                    <option value="<%= job.getId() %>" <%= (post != null && post.getJob() != null && post.getJob().getId() == job.getId() ? "selected" : "") %>>
                        <%= job.getTitle() %>
                    </option>
                <% } %>
            </select>

            <label>Chọn Category:</label>
            <select name="categoryId">
                <% for (JobCategory cat : categories) { %>
                    <option value="<%= cat.getId() %>" <%= (post != null && post.getCategory() != null && post.getCategory().getId() == cat.getId() ? "selected" : "") %>>
                        <%= cat.getName() %>
                    </option>
                <% } %>
            </select>

            <button type="submit"><%= (post != null ? "Cập nhật" : "Tạo mới") %></button>
        </form>
    </div>
</div>

<%@ include file="../../include/footer.jsp" %>
</body>
</html>
