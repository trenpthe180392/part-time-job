package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Job;
import model.JobCategory;
import model.Post;
import model.User;

public class PostDAO extends DBContext {

    // -------------------------
    // LẤY TOÀN BỘ POST + JOB + CATEGORY
    // -------------------------
    public List<Post> getAllPostsWithDetails() {
        List<Post> list = new ArrayList<>();

        String sql = """
        SELECT p.id AS post_id,
               p.thumbnail AS post_thumbnail,
               p.description AS post_description,
               p.status AS post_status,
               j.id AS job_id,
               j.title AS job_title,
               j.location AS job_location,
               j.salary AS job_salary,
               c.id AS category_id,
               c.name AS category_name
        FROM post p
        JOIN job j ON p.jobid = j.id
        JOIN job_category c ON p.job_category_id = c.id
        WHERE p.status = 'Open'
        ORDER BY p.id DESC
    """;

        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                JobCategory category = new JobCategory(
                        rs.getInt("category_id"),
                        rs.getString("category_name"),
                        null
                );

                Job job = new Job();
                job.setId(rs.getInt("job_id"));
                job.setTitle(rs.getString("job_title"));
                job.setLocation(rs.getString("job_location"));
                job.setSalary(rs.getDouble("job_salary"));
                job.setJobCategory(category);

                Post post = new Post();
                post.setId(rs.getInt("post_id"));
                post.setThumbnail(rs.getString("post_thumbnail"));
                post.setDescription(rs.getString("post_description"));
                post.setJob(job);
                post.setCategory(category);

                list.add(post);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void changePostStatus(int postId, String newStatus) {
        String sql = "UPDATE post SET status = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, newStatus);
            ps.setInt(2, postId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean createPost(Post post) {
        String sql = "INSERT INTO post (thumbnail, description, status, updateDate, userid, jobid, job_category_id) "
        + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, post.getThumbnail());
            ps.setString(2, post.getDescription());
            ps.setString(3, post.getStatus());

            // Chuyển java.sql.Date -> setDate
            ps.setDate(4, post.getUpdateDate());

            ps.setInt(5, post.getUser().getId());
            ps.setInt(6, post.getJob().getId());
            ps.setInt(7, post.getCategory().getId());

            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updatePost(Post post) {
        String sql = "UPDATE post SET thumbnail = ?, description = ?, status = ?, updateDate = ?, "
        + "jobid = ?, job_category_id = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, post.getThumbnail());
            ps.setString(2, post.getDescription());
            ps.setString(3, post.getStatus());

            // Chuyển java.sql.Date -> setDate
            ps.setDate(4, post.getUpdateDate());

            ps.setInt(5, post.getJob().getId());
            ps.setInt(6, post.getCategory().getId());
            ps.setInt(7, post.getId());

            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // -------------------------
    // LẤY DANH SÁCH ĐỊA ĐIỂM
    // -------------------------
    public List<String> getAllLocations() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT DISTINCT location FROM job WHERE location IS NOT NULL ORDER BY location ASC";
        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString("location"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // -------------------------
    // LẤY DANH SÁCH NGÀNH
    // -------------------------
    public List<JobCategory> getAllCategories() {
        List<JobCategory> list = new ArrayList<>();
        String sql = "SELECT id, name FROM job_category ORDER BY name";
        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                JobCategory c = new JobCategory();
                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                list.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // -------------------------
    // LẤY DANH SÁCH MỨC LƯƠNG
    // -------------------------
    public List<Double> getAllSalaries() {
        List<Double> list = new ArrayList<>();
        String sql = "SELECT DISTINCT salary FROM job WHERE salary IS NOT NULL ORDER BY salary ASC";
        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getDouble("salary"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // -------------------------
    // TÌM KIẾM POST THEO BỘ LỌC
    // -------------------------
    public List<Post> searchPosts(String keyword, String location, String categoryId, String salaryValue) {
        List<Post> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("""
            SELECT p.id AS post_id, p.thumbnail, p.description,
                   j.id AS job_id, j.title, j.location, j.salary,
                   c.id AS category_id, c.name AS category_name
            FROM post p
            JOIN job j ON p.jobid = j.id
            JOIN job_category c ON p.job_category_id = c.id
            WHERE 1=1
        """);

        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (j.title LIKE ? OR p.description LIKE ?)");
            params.add("%" + keyword + "%");
            params.add("%" + keyword + "%");
        }

        if (location != null && !location.isEmpty()) {
            sql.append(" AND j.location = ?");
            params.add(location);
        }

        if (categoryId != null && !categoryId.isEmpty()) {
            sql.append(" AND c.id = ?");
            params.add(Integer.parseInt(categoryId));
        }

        if (salaryValue != null && !salaryValue.isEmpty()) {
            sql.append(" AND j.salary = ?");
            params.add(Double.parseDouble(salaryValue));
        }

        sql.append(" ORDER BY p.id DESC");

        try (PreparedStatement ps = connection.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                JobCategory category = new JobCategory(
                        rs.getInt("category_id"),
                        rs.getString("category_name"),
                        null
                );

                Job job = new Job();
                job.setId(rs.getInt("job_id"));
                job.setTitle(rs.getString("title"));
                job.setLocation(rs.getString("location"));
                job.setSalary(rs.getDouble("salary"));
                job.setJobCategory(category);

                Post post = new Post();
                post.setId(rs.getInt("post_id"));
                post.setThumbnail(rs.getString("thumbnail"));
                post.setDescription(rs.getString("description"));
                post.setJob(job);
                post.setCategory(category);

                list.add(post);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Post> getPostsByUser(int userId) {
        List<Post> list = new ArrayList<>();
        String sql = """
        SELECT p.id, p.thumbnail, p.description, p.status, p.updateDate,
               j.id AS job_id, j.title AS job_title,
               jc.id AS category_id, jc.name AS category_name
        FROM post p
        JOIN job j ON p.jobid = j.id
        LEFT JOIN job_category jc ON p.job_category_id = jc.id
        WHERE p.userid = ?
    """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Post p = new Post();
                p.setId(rs.getInt("id"));
                p.setThumbnail(rs.getString("thumbnail"));
                p.setDescription(rs.getString("description"));
                p.setStatus(rs.getString("status")); // sửa: kiểu String
                p.setUpdateDate(rs.getDate("updateDate"));

                Job job = new Job();
                job.setId(rs.getInt("job_id"));
                job.setTitle(rs.getString("job_title"));
                p.setJob(job);

                JobCategory jc = new JobCategory();
                jc.setId(rs.getInt("category_id"));
                jc.setName(rs.getString("category_name"));
                p.setCategory(jc);

                list.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Post getPostById(int id) {
        String sql = """
            SELECT p.id as postId, p.thumbnail, p.description as postDescription, p.status, p.updateDate,
                   j.id as jobId, j.title as jobTitle, j.description as jobDescription, j.requirements, j.salary, 
                   j.location, j.working_hours, j.created_at, j.updated_at, 
                   c.id as categoryId, c.name as categoryName, c.description as categoryDescription,
                   u.id as userId, u.fullName as authorName
            FROM post p
            JOIN job j ON p.jobid = j.id
            LEFT JOIN job_category c ON j.job_categoryid = c.id
            JOIN [user] u ON p.userid = u.id
            WHERE p.id = ?
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Tạo Job
                Job job = new Job();
                job.setId(rs.getInt("jobId"));
                job.setTitle(rs.getString("jobTitle"));
                job.setDescription(rs.getString("jobDescription"));
                job.setRequirements(rs.getString("requirements"));
                job.setSalary(rs.getDouble("salary"));
                job.setLocation(rs.getString("location"));
                job.setWorkingHours(rs.getString("working_hours"));
                job.setCreatedAt(rs.getDate("created_at"));
                job.setUpdatedAt(rs.getDate("updated_at"));

                // Tạo JobCategory
                JobCategory category = new JobCategory();
                category.setId(rs.getInt("categoryId"));
                category.setName(rs.getString("categoryName"));
                category.setDescription(rs.getString("categoryDescription"));
                job.setJobCategory(category); // gắn vào Job

                // Tạo User
                User user = new User();
                user.setId(rs.getInt("userId"));
                user.setFullName(rs.getString("authorName"));

                // Tạo Post
                Post post = new Post();
                post.setId(rs.getInt("postId"));
                post.setThumbnail(rs.getString("thumbnail"));
                post.setDescription(rs.getString("postDescription"));
                post.setStatus(rs.getString("status"));
                post.setUpdateDate(rs.getDate("updateDate"));
                post.setUser(user);
                post.setJob(job);
                post.setCategory(category); // nếu cần lưu riêng category trong post

                return post;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
