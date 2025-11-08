package controller.employee;

import dal.PostDAO;
import dal.ApplicationDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.util.List;
import model.Post;
import model.Application;

@WebServlet("/employee/post-detail")
public class PostDetail extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idParam = request.getParameter("id");
        if (idParam == null || idParam.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/employee/home");
            return;
        }

        int postId;
        try {
            postId = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/employee/home");
            return;
        }

        PostDAO postDAO = new PostDAO();
        ApplicationDAO appDAO = new ApplicationDAO();

        Post post = postDAO.getPostById(postId);
        if (post == null) {
            response.sendRedirect(request.getContextPath() + "/employee/home");
            return;
        }

        List<Application> applications = appDAO.getApplicationsByPost(postId);

        request.setAttribute("post", post);
        request.setAttribute("applications", applications);

        request.getRequestDispatcher("/jsp/employee/post-detail.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String appIdParam = request.getParameter("applicationId");
        String newStatus = request.getParameter("newStatus");
        String postIdParam = request.getParameter("postId");

        if (appIdParam == null || newStatus == null || postIdParam == null) {
            response.sendRedirect(request.getContextPath() + "/employee/home");
            return;
        }

        try {
            int applicationId = Integer.parseInt(appIdParam);
            int postId = Integer.parseInt(postIdParam);

            ApplicationDAO appDAO = new ApplicationDAO();
            appDAO.updateStatus(applicationId, newStatus);

            response.sendRedirect(request.getContextPath() + "/employee/post-detail?id=" + postId);

        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/employee/home");
        }
    }

}
