package controller.admin;

import dal.UserDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;

@WebServlet(name = "UserManageServlet", urlPatterns = {"/admin/users"})
public class UserManageServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAO();

    // Hiển thị danh sách user
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<User> userList = userDAO.getAllUsers();
        request.setAttribute("userList", userList);
        request.getRequestDispatcher("/jsp/admin/user-list.jsp").forward(request, response);
    }

    // Xử lý xóa user
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String deleteId = request.getParameter("deleteId");
        if (deleteId != null && !deleteId.isEmpty()) {
            try {
                int id = Integer.parseInt(deleteId);
                userDAO.deleteUser(id);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        // Sau khi xóa, redirect về trang danh sách
        response.sendRedirect(request.getContextPath() + "/admin/users");
    }
}
