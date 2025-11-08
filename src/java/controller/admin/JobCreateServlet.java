package controller.admin;

import dal.JobDAO;
import dal.JobCategoryDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Job;
import model.JobCategory;

@WebServlet(name = "JobCreateServlet", urlPatterns = {"/admin/job-create"})
public class JobCreateServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Lấy danh sách category để hiển thị dropdown
        JobCategoryDAO categoryDAO = new JobCategoryDAO();
        List<JobCategory> categories = categoryDAO.getAllCategories();
        request.setAttribute("categories", categories);

        // Chuyển đến JSP
        request.getRequestDispatcher("/jsp/admin/job-create.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String requirements = request.getParameter("requirements");
        String location = request.getParameter("location");
        int categoryId = Integer.parseInt(request.getParameter("job_categoryid"));

        // Tạo đối tượng Job
        Job job = new Job();
        job.setTitle(title);
        job.setDescription(description);
        job.setRequirements(requirements);
        job.setLocation(location);

        JobCategory category = new JobCategory();
        category.setId(categoryId);
        job.setJobCategory(category);

        JobDAO jobDAO = new JobDAO();
        boolean success = jobDAO.insertJob(job);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/admin/jobs");
        } else {
            request.setAttribute("error", "Tạo Job thất bại!");
            doGet(request, response);
        }
    }
}
