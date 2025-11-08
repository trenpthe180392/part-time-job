<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.User" %>

<html>
    <head>
        <title>Danh sách User</title>
        <%@ include file="../../include/header.jsp" %>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-user.css">
    </head>
    <body>
        <h2>Danh sách User</h2>

        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Full Name</th>
                        <th>Email</th>
                        <th>Role</th>
                        <th>Delete</th>
                        <th>Detail</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        List<User> users = (List<User>) request.getAttribute("userList");
                        if (users != null) {
                            for (User u : users) {
                    %>
                    <tr>
                        <td><%= u.getId() %></td>
                        <td><%= u.getFullName() %></td>
                        <td><%= u.getEmail() %></td>
                        <td><%= u.getRoleId() %></td>
                        <td>
                            <form action="<%= request.getContextPath() %>/admin/users" method="post"
                                  onsubmit="return confirm('Bạn có chắc muốn xóa user này không?');">
                                <input type="hidden" name="deleteId" value="<%= u.getId() %>">
                                <button type="submit" class="delete-btn">Xóa</button>
                            </form>
                        </td>
                        <td>
                            <a href="${pageContext.request.contextPath}/admin/user-detail?id=<%= u.getId() %>" class="view-btn">Xem</a>
                        </td>

                    </tr>
                    <%
                            }
                        }
                    %>
                </tbody>
            </table>
        </div>
        <%@ include file="../../include/footer.jsp" %>
    </body>
</html>
