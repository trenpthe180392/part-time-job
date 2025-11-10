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

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Lấy thông tin từ request
        String userIdParam = request.getParameter("userId");
        String statusParam = request.getParameter("status");

        if (userIdParam != null && statusParam != null) {
            try {
                int userId = Integer.parseInt(userIdParam);
                int newStatus = Integer.parseInt(statusParam);

                // Lấy user từ database
                User user = userDAO.getUserById(userId);
                if (user != null) {
                    // Cập nhật status
                    user.setStatus(newStatus);
                    userDAO.updateUserStatus(user); // cần thêm hàm updateUserStatus trong UserDAO
                }

            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        // Redirect về danh sách user sau khi thay đổi
        response.sendRedirect(request.getContextPath() + "/admin/users");
    }
}
