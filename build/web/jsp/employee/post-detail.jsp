<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Chi tiết bài đăng</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/post-detail.css">
    </head>
    <body>

        <%@ include file="../../include/header.jsp" %>

        <div class="container">
            <h2>Chi tiết bài đăng</h2>

            <div class="post-detail">
                <c:if test="${not empty post.thumbnail}">
                    <img src="${post.thumbnail}" alt="Thumbnail" class="thumbnail">
                </c:if>
                <p><strong>Mô tả:</strong> <c:out value="${post.description}"/></p>
                <p><strong>Ngành nghề:</strong> <c:out value="${post.job != null ? post.job.title : 'Chưa xác định'}"/></p>
                <p><strong>Danh mục:</strong> <c:out value="${post.category != null ? post.category.name : 'Chưa xác định'}"/></p>
                <p><strong>Ngày cập nhật:</strong> <c:out value="${post.updateDate}"/></p>
                <p><strong>Trạng thái:</strong>
                    <span class="${post.active ? 'status-active' : 'status-inactive'}">
                        <c:out value="${post.active ? 'Hoạt động' : 'Ẩn'}"/>
                    </span>
                </p>
            </div>

            <div class="edit-post">
                <a href="${pageContext.request.contextPath}/employee/post-manage?id=${post.id}">
                    <button class="edit-button">Sửa bài đăng</button>
                </a>
            </div>

            <h3>Danh sách đơn ứng tuyển</h3>

            <c:choose>
                <c:when test="${empty applications}">
                    <p>Chưa có ứng viên nào nộp đơn.</p>
                </c:when>
                <c:otherwise>
                    <table class="applications-table">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Tên ứng viên</th>
                                <th>Email</th>
                                <th>Điện thoại</th>
                                <th>CV</th>
                                <th>Ngày nộp</th>
                                <th>Trạng thái</th>
                                <th>Hành động</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="app" items="${applications}">
                                <tr>
                                    <td><c:out value="${app.id}"/></td>
                                    <td><c:out value="${app.user != null ? app.user.fullName : 'Chưa xác định'}"/></td>
                                    <td><c:out value="${app.user != null ? app.user.email : ''}"/></td>
                                    <td><c:out value="${app.user != null ? app.user.mobile : ''}"/></td>
                                    <td>
                                        <c:if test="${not empty app.cvFile}">
                                            <a href="${pageContext.request.contextPath}/uploads/${app.cvFile}" target="_blank">Xem CV</a>
                                        </c:if>
                                        <c:if test="${empty app.cvFile}">
                                            Chưa có CV
                                        </c:if>
                                    </td>
                                    <td><c:out value="${app.appliedDate}"/></td>
                                    <td><c:out value="${app.status}"/></td>
                                    <td>
                                        <form action="${pageContext.request.contextPath}/employee/post-detail" method="post" class="status-form">
                                            <input type="hidden" name="applicationId" value="${app.id}"/>
                                            <input type="hidden" name="postId" value="${post.id}"/>
                                            <select name="newStatus">
                                                <option value="Pending" ${app.status eq 'Pending' ? 'selected' : ''}>Pending</option>
                                                <option value="Accepted" ${app.status eq 'Accepted' ? 'selected' : ''}>Accepted</option>
                                                <option value="Rejected" ${app.status eq 'Rejected' ? 'selected' : ''}>Rejected</option>
                                            </select>
                                            <button type="submit">Cập nhật</button>
                                        </form>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:otherwise>
            </c:choose>
        </div>
        <%@ include file="../../include/footer.jsp" %>
    </body>
</html>
