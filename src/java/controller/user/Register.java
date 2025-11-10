package controller.user;

import dal.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import model.User;

@WebServlet(name = "Register", urlPatterns = {"/Register"})
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024, // 1MB
        maxFileSize = 1024 * 1024 * 5, // 5MB
        maxRequestSize = 1024 * 1024 * 10 // 10MB
)
public class Register extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("jsp/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // Lấy dữ liệu từ form
        String fullName = request.getParameter("fullName");
        String gender = request.getParameter("gender");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String password = request.getParameter("password");

        // Validate số điện thoại
        if (mobile == null || !mobile.matches("\\d{10,11}")) {
            request.setAttribute("error", "Số điện thoại không hợp lệ! Vui lòng nhập 10-11 chữ số.");
            request.getRequestDispatcher("jsp/register.jsp").forward(request, response);
            return;
        }

        UserDAO userDAO = new UserDAO();

        // Kiểm tra email đã tồn tại chưa
        User existingUser = userDAO.getUserByEmail(email);
        if (existingUser != null) {
            request.setAttribute("error", "Email này đã được đăng ký!");
            request.getRequestDispatcher("jsp/register.jsp").forward(request, response);
            return;
        }

        // Xử lý upload avatar
        Part avatarPart = request.getPart("avatar");
        String avatarFileName = null;
        if (avatarPart != null && avatarPart.getSize() > 0) {
            // Tạo tên file duy nhất
            avatarFileName = System.currentTimeMillis() + "_" + avatarPart.getSubmittedFileName();
            String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdir();
            }

            avatarPart.write(uploadPath + File.separator + avatarFileName);
        }

        // Tạo user mới đầy đủ thông tin
        User newUser = new User();
        newUser.setFullName(fullName);
        newUser.setGender(gender);
        newUser.setEmail(email);
        newUser.setMobile(mobile);
        newUser.setPassword(password);
        newUser.setAvatar(avatarFileName); // lưu tên file vào DB
        newUser.setRoleId(3); // student
        newUser.setJobId(0); // mặc định chưa assign job
        newUser.setStatus(1); // active

        boolean success = userDAO.insertUser(newUser);

        if (success) {
            response.sendRedirect("jsp/login.jsp");
        } else {
            request.setAttribute("error", "Đăng ký thất bại, vui lòng thử lại!");
            request.getRequestDispatcher("jsp/register.jsp").forward(request, response);
        }
    }
}
