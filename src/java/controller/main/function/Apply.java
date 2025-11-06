package controller;

import dal.ApplicationDAO;
import model.Application;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;

@WebServlet("/apply")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024 * 2, // 2MB - lưu tạm trong bộ nhớ
        maxFileSize = 1024 * 1024 * 10, // 10MB - giới hạn 1 file
        maxRequestSize = 1024 * 1024 * 50 // 50MB - tổng request
)
public class Apply extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("account");

        // Nếu chưa đăng nhập → chuyển tới trang login
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/Login");
            return;
        }

        // Nếu đã đăng nhập → chuyển tới trang apply.jsp để nhập thông tin
        String jobId = request.getParameter("id");
        request.setAttribute("jobId", jobId);
        request.getRequestDispatcher("/jsp/apply.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User user = (User) request.getSession().getAttribute("account");
        if (user == null) {
            // Chưa đăng nhập
            request.setAttribute("error", "Vui lòng đăng nhập trước khi ứng tuyển!");
            request.getRequestDispatcher("jsp/login.jsp").forward(request, response);
            return;
        }

        int postId = Integer.parseInt(request.getParameter("postid"));
        int userId = user.getId();
        String message = request.getParameter("message");
        String interviewDateStr = request.getParameter("interview_date");
        Date interviewDate = (interviewDateStr == null || interviewDateStr.isEmpty())
                ? null : Date.valueOf(interviewDateStr);

        ApplicationDAO dao = new ApplicationDAO();

        // Kiểm tra user đã apply chưa
        if (dao.hasUserApplied(userId)) {
            request.setAttribute("error", "Bạn đã ứng tuyển rồi, không thể nộp thêm đơn.");
            request.getRequestDispatcher("jsp/apply.jsp").forward(request, response);
            return;
        }

        // Upload file CV
        Part filePart = request.getPart("cv_file");
        String fileName = System.currentTimeMillis() + "_" + filePart.getSubmittedFileName();
        String uploadPath = getServletContext().getRealPath("") + "uploads";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdir();
        }
        filePart.write(uploadPath + File.separator + fileName);

        // Tạo Application object
        Application app = new Application();
        app.setAppliedDate(Date.valueOf(LocalDate.now()));
        app.setStatus("Pending");
        app.setCvFile(fileName);
        app.setMessage(message);
        app.setInterviewDate(interviewDate);
        app.setPostId(postId);
        app.setUserId(userId);

        try {
            dao.insert(app);
            request.setAttribute("success", "Ứng tuyển thành công! Chúng tôi sẽ liên hệ sớm.");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Có lỗi xảy ra khi ứng tuyển. Vui lòng thử lại sau!");
        }

        request.getRequestDispatcher("jsp/apply.jsp").forward(request, response);
    }
}
