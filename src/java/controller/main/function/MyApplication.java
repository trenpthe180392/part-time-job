package controller;

import dal.ApplicationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Application;
import model.User;
import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/MyApplication")
@MultipartConfig
public class MyApplication extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User user = (User) request.getSession().getAttribute("account");
        if (user == null) {
            response.sendRedirect("jsp/login.jsp");
            return;
        }

        ApplicationDAO dao = new ApplicationDAO();
        List<Application> list = dao.getApplicationsByUser(user.getId());

        request.setAttribute("applications", list);
        request.getRequestDispatcher("jsp/myApplications.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        ApplicationDAO dao = new ApplicationDAO();
        String action = request.getParameter("action");
        int id = Integer.parseInt(request.getParameter("id"));

        if ("delete".equals(action)) {
            dao.deleteApplication(id);
        } else if ("update".equals(action)) {
            String status = request.getParameter("status");
            String message = request.getParameter("message");
            String interviewDateStr = request.getParameter("interviewDate");

            Date interviewDate = null;
            if (interviewDateStr != null && !interviewDateStr.isEmpty()) {
                interviewDate = Date.valueOf(interviewDateStr);
            }

            // Xử lý file upload
            Part filePart = request.getPart("cvFile");
            String fileName = null;

            if (filePart != null && filePart.getSize() > 0) {
                fileName = new File(filePart.getSubmittedFileName()).getName();
                String uploadPath = getServletContext().getRealPath("/") + "uploads";
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) uploadDir.mkdir();
                filePart.write(uploadPath + File.separator + fileName);
            } else {
                // Nếu không upload mới, giữ nguyên file cũ
                fileName = dao.getCvFileById(id);
            }

            dao.updateApplication(id, status, fileName, message, interviewDate);
        }

        response.sendRedirect("MyApplication");
    }
}
