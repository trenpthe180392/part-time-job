package controller.employee;

import dal.PostDAO;
import dal.JobDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.sql.Date;
import java.util.List;
import model.Post;
import model.User;
import model.Job;
import model.JobCategory;

@WebServlet(name = "PostManageServlet", urlPatterns = {"/employee/post-manage"})
@MultipartConfig(fileSizeThreshold = 1024*1024*1, maxFileSize = 1024*1024*10, maxRequestSize = 1024*1024*15)
public class PostManage extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PostDAO postDAO = new PostDAO();
        JobDAO jobDAO = new JobDAO();

        List<Job> jobs = jobDAO.getAllJobs();
        List<JobCategory> categories = postDAO.getAllCategories();

        request.setAttribute("jobs", jobs);
        request.setAttribute("categories", categories);

        String idParam = request.getParameter("id");
        if (idParam != null && !idParam.trim().isEmpty()) {
            try {
                int postId = Integer.parseInt(idParam);
                Post post = postDAO.getPostById(postId);
                if (post != null) {
                    request.setAttribute("post", post);
                }
            } catch (NumberFormatException e) {}
        }

        request.getRequestDispatcher("/jsp/employee/post-form.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("account") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        User user = (User) session.getAttribute("account");

        String idParam = request.getParameter("id");
        String description = request.getParameter("description");
        String status = request.getParameter("status");
        String jobIdParam = request.getParameter("jobId");
        String categoryIdParam = request.getParameter("categoryId");

        if (description == null || status == null || jobIdParam == null || categoryIdParam == null) {
            response.sendRedirect(request.getContextPath() + "/employee/home");
            return;
        }

        try {
            int jobId = Integer.parseInt(jobIdParam);
            int categoryId = Integer.parseInt(categoryIdParam);

            JobCategory category = new JobCategory();
            category.setId(categoryId);

            Job job = new Job();
            job.setId(jobId);
            job.setJobCategory(category);

            Post post = new Post();
            post.setDescription(description);
            post.setStatus(status);
            post.setUpdateDate(new Date(System.currentTimeMillis()));
            post.setUser(user);
            post.setJob(job);
            post.setCategory(category);

            PostDAO postDAO = new PostDAO();

            // Xử lý upload file
            Part filePart = request.getPart("thumbnailFile");
            String thumbnailPath = null;
            if (filePart != null && filePart.getSize() > 0) {
                String fileName = Path.of(filePart.getSubmittedFileName()).getFileName().toString();
                String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) uploadDir.mkdir();
                filePart.write(uploadPath + File.separator + fileName);
                thumbnailPath = "uploads/" + fileName;
            }

            if (idParam == null || idParam.isEmpty()) {
                // Tạo mới
                post.setThumbnail(thumbnailPath != null ? thumbnailPath : "");
                postDAO.createPost(post);
            } else {
                // Cập nhật
                int postId = Integer.parseInt(idParam);
                post.setId(postId);
                if (thumbnailPath != null) post.setThumbnail(thumbnailPath);
                else {
                    Post oldPost = postDAO.getPostById(postId);
                    post.setThumbnail(oldPost.getThumbnail());
                }
                postDAO.updatePost(post);
            }

            response.sendRedirect(request.getContextPath() + "/employee/home");

        } catch (NumberFormatException e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/employee/home");
        }
    }
}

