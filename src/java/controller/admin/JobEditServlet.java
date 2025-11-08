package controller.admin;

import dal.JobDAO;
import dal.JobCategoryDAO;
import model.Job;
import model.JobCategory;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "JobEditServlet", urlPatterns = {"/admin/job-edit"})
public class JobEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int jobId = Integer.parseInt(request.getParameter("id"));

        JobDAO jobDAO = new JobDAO();
        Job job = jobDAO.getJobById(jobId);

        JobCategoryDAO categoryDAO = new JobCategoryDAO();
        List<JobCategory> categories = categoryDAO.getAllCategories();

        request.setAttribute("job", job);
        request.setAttribute("categories", categories);

        request.getRequestDispatcher("/jsp/admin/job-edit.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        int id = Integer.parseInt(request.getParameter("id"));
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String requirements = request.getParameter("requirements");
        String location = request.getParameter("location");
        int salary = Integer.parseInt(request.getParameter("salary"));
        String workingHours = request.getParameter("workingHours");
        int categoryId = Integer.parseInt(request.getParameter("job_categoryid"));

        // chuẩn hóa workingHours thành HH:mm:ss
        if (workingHours != null) {
            if (workingHours.matches("\\d{1,2}")) {
                workingHours = String.format("%02d:00:00", Integer.parseInt(workingHours));
            } else if (workingHours.matches("\\d{1,2}:\\d{2}")) {
                workingHours = workingHours + ":00";
            }
        }

        Job job = new Job();
        job.setId(id);
        job.setTitle(title);
        job.setDescription(description);
        job.setRequirements(requirements);
        job.setLocation(location);
        job.setSalary(salary);
        job.setWorkingHours(workingHours);

        JobCategory cat = new JobCategory();
        cat.setId(categoryId);
        job.setJobCategory(cat);

        JobDAO jobDAO = new JobDAO();
        boolean success = jobDAO.updateJob(job);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/admin/jobs");
        } else {
            request.setAttribute("error", "Cập nhật Job thất bại!");
            doGet(request, response);
        }
    }
}
