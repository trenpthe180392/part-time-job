<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, model.Application" %>
<!DOCTYPE html>
<html>
<head>
    <title>Danh sách đơn ứng tuyển</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head>
<body>
<h2>Danh sách đơn ứng tuyển</h2>

<table border="1" cellpadding="8" cellspacing="0">
    <tr>
        <th>ID</th>
        <th>Ứng viên</th>
        <th>Email</th>
        <th>Job</th>
        <th>Ngày nộp</th>
        <th>CV</th>
        <th>Trạng thái</th>
        <th>Thay đổi</th>
    </tr>
    <%
        List<Application> list = (List<Application>) request.getAttribute("applications");
        if (list != null) {
            for (Application a : list) {
    %>
    <tr>
        <td><%= a.getId() %></td>
        <td><%= a.getUserName() %></td>
        <td><%= a.getUserEmail() %></td>
        <td><%= a.getJobTitle() %></td>
        <td><%= a.getAppliedDate() %></td>
        <td><a href="<%=request.getContextPath()%>/uploads/<%=a.getCvFile()%>" target="_blank">Xem CV</a></td>
        <td><%= a.getStatus() %></td>
        <td>
            <form method="post" action="<%=request.getContextPath()%>/employee/applications">
                <input type="hidden" name="appId" value="<%= a.getId() %>">
                <input type="hidden" name="postId" value="<%= a.getPostId() %>">
                <select name="status">
                    <option value="Pending" <%= "Pending".equals(a.getStatus())?"selected":"" %>>Pending</option>
                    <option value="Accepted" <%= "Accepted".equals(a.getStatus())?"selected":"" %>>Accepted</option>
                    <option value="Rejected" <%= "Rejected".equals(a.getStatus())?"selected":"" %>>Rejected</option>
                </select>
                <button type="submit">Lưu</button>
            </form>
        </td>
    </tr>
    <%
            }
        } else {
    %>
    <tr><td colspan="8">Không có dữ liệu</td></tr>
    <% } %>
</table>

</body>
</html>
