package controller.employee;

import dal.PostDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Post;
import model.User;

@WebServlet(name = "EmployeeHomeServlet", urlPatterns = {"/employee/home"})
public class EmployeeHomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("account") == null) {
            response.sendRedirect(request.getContextPath() + "/login"); // nếu chưa đăng nhập
            return;
        }

        User user = (User) session.getAttribute("account");

        PostDAO postDAO = new PostDAO();
        List<Post> posts = postDAO.getPostsByUser(user.getId()); // lấy bài của user

        request.setAttribute("posts", posts);
        request.getRequestDispatcher("/jsp/employee/home.jsp").forward(request, response);
    }
}
