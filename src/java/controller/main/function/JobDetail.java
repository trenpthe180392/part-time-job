package controller;

import dal.JobDAO;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import model.Job;

@WebServlet("/JobDetail")
public class JobDetail extends HttpServlet {
    private JobDAO jobDAO = new JobDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String jobIdStr = request.getParameter("jobId");
        if (jobIdStr != null) {
            try {
                int jobId = Integer.parseInt(jobIdStr);
                Job job = jobDAO.getJobById(jobId);

                if (job != null) {
                    request.setAttribute("job", job);
                    request.getRequestDispatcher("/jsp/job-detail.jsp").forward(request, response);
                } else {
                    response.sendRedirect(request.getContextPath() + "/home?error=JobNotFound");
                }

            } catch (NumberFormatException e) {
                response.sendRedirect(request.getContextPath() + "/home?error=InvalidJobId");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/home");
        }
    }
}
