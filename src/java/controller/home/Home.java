package controller.home;

import dal.JobDAO;
import dal.PostDAO;
import dal.JobCategoryDAO;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import model.Post;
import model.JobCategory;

@WebServlet(name = "Home", urlPatterns = {"/home"})
public class Home extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        // Nhận tham số lọc (có thể null nếu chưa chọn)
        String keyword = request.getParameter("keyword");
        String location = request.getParameter("location");
        String categoryId = request.getParameter("category");
        String salaryValue = request.getParameter("salary");

        // Gọi DAO
        PostDAO dao = new PostDAO();

        // Nếu có keyword hoặc filter -> search, ngược lại -> getAll
        List<Post> posts;
        if ((keyword != null && !keyword.trim().isEmpty()) ||
            (location != null && !location.isEmpty()) ||
            (categoryId != null && !categoryId.isEmpty()) ||
            (salaryValue != null && !salaryValue.isEmpty())) {
            posts = dao.searchPosts(keyword, location, categoryId, salaryValue);
        } else {
            posts = dao.getAllPostsWithDetails();
        }

        // Lấy dữ liệu cho các dropdown filter
        List<String> locations = dao.getAllLocations();
        List<JobCategory> categories = dao.getAllCategories();
        List<Double> salaries = dao.getAllSalaries();

        // Đưa dữ liệu xuống JSP
        request.setAttribute("posts", posts);
        request.setAttribute("locations", locations);
        request.setAttribute("categories", categories);
        request.setAttribute("salaries", salaries);

        // Giữ lại giá trị đã chọn (để hiển thị selected trong JSP)
        request.setAttribute("selectedKeyword", keyword);
        request.setAttribute("selectedLocation", location);
        request.setAttribute("selectedCategory", categoryId);
        request.setAttribute("selectedSalary", salaryValue);

        // Forward sang JSP
        request.getRequestDispatcher("/jsp/home.jsp").forward(request, response);
    }
}
