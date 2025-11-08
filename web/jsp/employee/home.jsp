<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Post" %>

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <%@ include file="../../include/header.jsp" %>
        <title>Employee Home</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/employee-home.css">
    </head>
    <body>
        <div class="container">
            <h2>Danh sách bài đã đăng</h2>

            <!-- Link tạo bài mới -->
            <div style="margin-bottom: 20px;">
                <a href="<%= request.getContextPath() %>/employee/post-manage" class="create-post-btn">
                    Tạo bài đăng mới
                </a>
            </div>

            <%
                List<Post> posts = (List<Post>) request.getAttribute("posts");
                if (posts == null || posts.isEmpty()) {
            %>
            <p class="no-posts">Chưa có bài đăng nào.</p>
            <%
                } else {
            %>
            <table class="posts-table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Thumbnail</th>
                        <th>Mô tả</th>
                        <th>Job</th>
                        <th>Category</th>
                        <th>Ngày cập nhật</th>
                        <th>Trạng thái</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        for (Post post : posts) {
                    %>
                    <tr>
                        <td>
                            <a href="<%= request.getContextPath() %>/employee/post-detail?id=<%= post.getId() %>">
                                <%= post.getId() %>
                            </a>
                        </td>
                        <td>
                            <a href="<%= request.getContextPath() %>/employee/post-detail?id=<%= post.getId() %>">
                                <img src="<%= request.getContextPath() + "/" + post.getThumbnail() %>" class="thumbnail-img" alt="thumbnail">
                            </a>
                        </td>
                        <td><%= post.getDescription() %></td>
                        <td><%= post.getJob().getTitle() %></td>
                        <td><%= post.getCategory() != null ? post.getCategory().getName() : "Chưa có" %></td>
                        <td><%= post.getUpdateDate() %></td>
                        <td>
                            <form action="<%= request.getContextPath() %>/employee/home" method="post">
                                <input type="hidden" name="postId" value="<%= post.getId() %>">
                                <select name="newStatus">
                                    <option value="Open" <%= "Open".equals(post.getStatus()) ? "selected" : "" %>>Open</option>
                                    <option value="Closed" <%= "Closed".equals(post.getStatus()) ? "selected" : "" %>>Closed</option>
                                </select>
                                <button type="submit">Cập nhật</button>
                            </form>
                        </td>
                    </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>
            <%
                }
            %>
        </div>
        <%@ include file="../../include/footer.jsp" %>
    </body>
</html>
