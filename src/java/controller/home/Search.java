package controller.home;

import dal.PostDAO;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import model.Post;



    @WebServlet(name="SearchController", urlPatterns={"/search"})
public class Search extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String keyword = request.getParameter("keyword");
        String location = request.getParameter("location");
        String categoryId = request.getParameter("category");
        String salaryRange = request.getParameter("salary");
        
        PostDAO dao = new PostDAO();
        List<Post> posts = dao.searchPosts(keyword, location, categoryId, salaryRange);

        request.setAttribute("posts", posts);
        request.getRequestDispatcher("/jsp/home.jsp").forward(request, response);
    }
}

