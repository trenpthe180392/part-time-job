package controller;

import dal.PostDAO;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import model.Post;

@WebServlet("/JobDetail")
public class JobDetail extends HttpServlet {

    private PostDAO postDAO = new PostDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String postIdStr = request.getParameter("postId");
        if (postIdStr != null && !postIdStr.isEmpty()) {
            try {
                int postId = Integer.parseInt(postIdStr);
                Post post = postDAO.getPostById(postId);

                if (post != null) {
                    request.setAttribute("post", post);
                    request.getRequestDispatcher("/jsp/job-detail.jsp").forward(request, response);
                } else {
                    response.sendRedirect(request.getContextPath() + "/home?error=PostNotFound");
                }

            } catch (NumberFormatException e) {
                response.sendRedirect(request.getContextPath() + "/home?error=InvalidPostId");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/home");
        }
    }
}
