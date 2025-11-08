package controller.admin;

import dal.JobDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Job;

@WebServlet(name = "JobListServlet", urlPatterns = {"/admin/jobs"})
public class JobListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        JobDAO jobDAO = new JobDAO();
        List<Job> jobs = jobDAO.getAllJobs(); // Lấy danh sách tất cả Job
        request.setAttribute("jobs", jobs);
        request.getRequestDispatcher("/jsp/admin/job-list.jsp").forward(request, response);
    }
}
