package controller.user;

import dal.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import model.User;

@WebServlet(name = "Login", urlPatterns = {"/Login"})
public class Login extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("jsp/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UserDAO userDAO = new UserDAO();
        User user = userDAO.login(email, password);

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("account", user);

            // Phân quyền theo roleid
            int role = user.getRoleId();
            switch (role) {
                case 1: // Admin
                    response.sendRedirect(request.getContextPath() + "/admin/dashboard");
                    break;
                case 2: // Employee (người đăng tin)
                    response.sendRedirect(request.getContextPath() + "/employee/home");
                    break;
                case 3: // Student (ứng viên)
                    response.sendRedirect(request.getContextPath() + "/home");
                    break;
                default:
                    // Nếu role không xác định
                    response.sendRedirect(request.getContextPath() + "/home");
                    break;
            }
        } else {
            request.setAttribute("error", "Email hoặc mật khẩu không chính xác!");
            request.getRequestDispatcher("jsp/login.jsp").forward(request, response);
        }
    }
}
