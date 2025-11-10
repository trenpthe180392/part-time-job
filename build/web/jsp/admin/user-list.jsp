<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.User" %>

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Danh sách User</title>
        <%@ include file="../../include/header.jsp" %>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-user.css">
    </head>
    <body>
        <div class="container">
            <h2>Danh sách User</h2>

            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Full Name</th>
                            <th>Email</th>
                            <th>Gender</th>
                            <th>Role</th>
                            <th>Status</th>
                            <th>Created At</th>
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
                            <td><%= u.getGender() != null ? u.getGender() : "-" %></td>

                            <!-- Role hiển thị tên -->
                            <td>
                                <%= (u.getRoleId() == 1) ? "Admin" :
                                    (u.getRoleId() == 2) ? "Employee" :
                                    (u.getRoleId() == 3) ? "Student" : "Unknown" %>
                            </td>

                            <!-- Status -->
                            <td>
                                <form action="${pageContext.request.contextPath}/admin/users" method="post" style="display:inline;">
                                    <input type="hidden" name="userId" value="<%= u.getId() %>">
                                    <input type="hidden" name="status" value="<%= u.getStatus() == 1 ? 0 : 1 %>">
                                    <button type="submit">
                                        <%= u.getStatus() == 1 ? "Block" : "Activate" %>
                                    </button>
                                </form>
                            </td>


                            <td><%= u.getCreatedAt() != null ? u.getCreatedAt() : "-" %></td>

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
        </div>

        <%@ include file="../../include/footer.jsp" %>
    </body>
</html>
