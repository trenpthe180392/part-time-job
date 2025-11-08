package controller.user;

import dal.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import model.User;

@WebServlet(name = "Register", urlPatterns = {"/Register"})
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

        String fullName = request.getParameter("fullName");
        String gender = request.getParameter("gender");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String password = request.getParameter("password");

        // Validate số điện thoại (chỉ gồm 10-11 chữ số)
        if (mobile == null || !mobile.matches("\\d{10,11}")) {
            request.setAttribute("error", "Số điện thoại không hợp lệ! Vui lòng nhập 10-11 chữ số.");
            request.getRequestDispatcher("jsp/register.jsp").forward(request, response);
            return;
        }

        UserDAO userDAO = new UserDAO();

        User existingUser = userDAO.getUserByEmail(email);
        if (existingUser != null) {
            request.setAttribute("error", "Email này đã được đăng ký!");
            request.getRequestDispatcher("jsp/register.jsp").forward(request, response);
            return;
        }

        User newUser = new User(fullName, gender, email, mobile, password, null, 3);

        boolean success = userDAO.insertUser(newUser);

        if (success) {
            response.sendRedirect("jsp/login.jsp");
        } else {
            request.setAttribute("error", "Đăng ký thất bại, vui lòng thử lại!");
            request.getRequestDispatcher("jsp/register.jsp").forward(request, response);
        }
    }

}
