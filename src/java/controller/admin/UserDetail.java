package controller.admin;

import dal.UserDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import model.User;

@WebServlet(name = "UserDetailServlet", urlPatterns = {"/admin/user-detail"})
public class UserDetail extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String idParam = request.getParameter("id");
        if (idParam != null) {
            try {
                int id = Integer.parseInt(idParam);
                UserDAO userDAO = new UserDAO();
                User user = userDAO.getUserById(id);
                request.setAttribute("user", user);
                request.getRequestDispatcher("/jsp/admin/user-detail.jsp").forward(request, response);
            } catch (NumberFormatException e) {
                response.sendRedirect(request.getContextPath() + "/admin/users");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/admin/users");
        }
    }
}
