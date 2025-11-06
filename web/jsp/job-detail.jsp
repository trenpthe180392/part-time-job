<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>${job.title}</title>
        <%@ include file="../include/header.jsp" %>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/job-detail.css">
    </head>
    <body>

        <div class="job-detail-container">

            <!-- PHẦN TRÊN -->
            <div class="job-header">
                <h2>${job.title}</h2>
                <p class="salary">${job.salary} đ/tháng</p>
                <div class="job-meta">
                    <p><i class="fa fa-map-marker"></i> ${job.location}</p>
                    <p><i class="fa fa-clock"></i> Cập nhật: ${job.updatedAt}</p>
                </div>
                <div class="action-buttons">
                    <a href="${pageContext.request.contextPath}/apply?id=${job.id}" class="apply-btn">Ứng tuyển ngay</a>
                    <a class="call-btn">
                        <i class="fa fa-phone"></i> 033 953 ****
                    </a>
                </div>

                <!-- THÔNG TIN CƠ BẢN -->
                <div class="job-info-section">
                    <h3>Thông tin cơ bản</h3>
                    <div class="info-grid">
                        <div><strong>Ngành nghề:</strong> ${job.jobCategory.name}</div>
                        <div><strong>Lương:</strong> ${job.salary} đ</div>
                    </div>
                </div>

                <!-- MÔ TẢ -->
                <div class="job-description">
                    <h3>Mô tả công việc</h3>
                    <p>${job.description}</p>
                </div>

                <!-- YÊU CẦU -->
                <div class="job-requirements">
                    <h3>Yêu cầu công việc</h3>
                    <p>${job.requirements}</p>
                </div>
            </div>
            <%@ include file="../include/footer.jsp" %>
    </body>

</html>
