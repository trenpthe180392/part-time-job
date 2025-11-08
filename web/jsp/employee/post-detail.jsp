<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="../../include/header.jsp" %>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/post-detail.css">

<div class="container">
    <h2>Chi tiết bài đăng</h2>

    <div class="post-detail">
        <img src="${post.thumbnail}" alt="Thumbnail" class="thumbnail">
        <p><strong>Mô tả:</strong> ${post.description}</p>
        <p><strong>Ngành nghề:</strong> ${post.job.title}</p>
        <p><strong>Danh mục:</strong> ${post.category.name}</p>
        <p><strong>Ngày cập nhật:</strong> ${post.updateDate}</p>
        <p><strong>Trạng thái:</strong>
            <span class="${post.active ? 'status-active' : 'status-inactive'}">
                ${post.active ? 'Hoạt động' : 'Ẩn'}
            </span>
        </p>
    </div>

    <h3>Danh sách đơn ứng tuyển</h3>

    <c:if test="${empty applications}">
        <p>Chưa có ứng viên nào nộp đơn.</p>
    </c:if>

    <c:if test="${not empty applications}">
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
                        <td>${app.id}</td>
                        <td>${app.user.fullName}</td>
                        <td>${app.user.email}</td>
                        <td>${app.user.mobile}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/uploads/${app.cvFile}" target="_blank">
                                Xem CV
                            </a>
                        </td>
                        <td>${app.appliedDate}</td>
                        <td>${app.status}</td>
                        <td>
                            <!-- Form cập nhật trạng thái -->
                            <form action="${pageContext.request.contextPath}/employee/post-detail" method="post" style="display:inline;">
                                <input type="hidden" name="applicationId" value="${app.id}">
                                <input type="hidden" name="postId" value="${post.id}">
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
    </c:if>
</div>
