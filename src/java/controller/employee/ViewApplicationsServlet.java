package controller.employee;

import dal.ApplicationDAO;
import dal.PostDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import model.Application;
import model.Post;
import model.User;

@WebServlet(name = "ViewApplicationsServlet", urlPatterns = {"/employee/applications"})
public class ViewApplicationsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("account") == null){
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("account");

        // chỉ employee mới vào được
        if(user.getRoleId() != 2){
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }

        PostDAO dao = new PostDAO();
        List<Post> posts = dao.getPostsByUser(user.getId());

        request.setAttribute("posts", posts);
        request.getRequestDispatcher("/jsp/employee/home.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int appId = Integer.parseInt(request.getParameter("appId"));
        String status = request.getParameter("status");

        ApplicationDAO dao = new ApplicationDAO();
        dao.updateStatus(appId, status);

        // Quay lại danh sách cùng postId
        int postId = Integer.parseInt(request.getParameter("postId"));
        response.sendRedirect(request.getContextPath() + "/employee/applications?postId=" + postId);
    }
}
