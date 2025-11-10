<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Trang chủ</title>
        <%@ include file="../include/header.jsp" %>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/home.css">
    </head>
    <body>

        <!-- Bộ lọc -->
        <div class="filter-container">
            <form action="home" method="get" class="filter-form">
                <select name="location">
                    <option value="">Tất cả địa điểm</option>
                    <c:forEach var="loc" items="${locations}">
                        <option value="${loc}" ${loc == selectedLocation ? 'selected' : ''}>${loc}</option>
                    </c:forEach>
                </select>

                <select name="category">
                    <option value="">Tất cả ngành</option>
                    <c:forEach var="c" items="${categories}">
                        <option value="${c.id}" ${c.id == selectedCategory ? 'selected' : ''}>${c.name}</option>
                    </c:forEach>
                </select>

                <select name="salary">
                    <option value="">Tất cả mức lương</option>
                    <c:forEach var="s" items="${salaries}">
                        <option value="${s}" ${s == selectedSalary ? 'selected' : ''}>${s}đ</option>
                    </c:forEach>
                </select>

                <button type="submit" class="btn-search">Lọc</button>
            </form>
        </div>

        <!-- Danh sách bài đăng -->
        <!-- home.jsp -->
        <div class="post-section">
            <div class="post-list">
                <c:forEach var="p" items="${posts}">
                    <a href="${pageContext.request.contextPath}/JobDetail?postId=${p.id}" class="job-card-link">
                        <div class="job-card">
                            <img src="${p.thumbnail}" alt="thumbnail" width="80" height="80">
                            <div class="job-info">
                                <h3>${p.job.title}</h3>
                                <p>${p.description}</p>
                                <p>Ngành: ${p.category.name}</p>
                                <p>Địa điểm: ${p.job.location}</p>
                                <p>Lương: ${p.job.salary}đ</p>
                            </div>
                        </div>
                    </a>
                </c:forEach>
            </div>
        </div>
        <%@ include file="../include/footer.jsp" %>
    </body>
</html>
