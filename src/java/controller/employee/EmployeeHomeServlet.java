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
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("account");
        PostDAO postDAO = new PostDAO();
        List<Post> posts = postDAO.getPostsByUser(user.getId());

        request.setAttribute("posts", posts);
        request.getRequestDispatcher("/jsp/employee/home.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String postIdParam = request.getParameter("postId");
        String newStatus = request.getParameter("newStatus");

        if (postIdParam != null && newStatus != null) {
            try {
                int postId = Integer.parseInt(postIdParam);
                PostDAO postDAO = new PostDAO();
                postDAO.changePostStatus(postId, newStatus); // update status
            } catch (NumberFormatException e) {
                // lỗi parse int -> có thể log nếu muốn
            }
        }

        // Luôn redirect về home để tránh resubmit form
        response.sendRedirect(request.getContextPath() + "/employee/home");
    }
}

