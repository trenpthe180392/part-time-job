package dal;

import model.Application;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import model.User;

public class ApplicationDAO extends DBContext {

    public List<Application> getApplicationsByUser(int userId) {
        List<Application> list = new ArrayList<>();
        String sql = "SELECT * FROM application WHERE userid = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Application a = new Application();
                a.setId(rs.getInt("id"));
                a.setAppliedDate(rs.getDate("applied_date"));
                a.setStatus(rs.getString("status"));
                a.setCvFile(rs.getString("cv_file"));
                a.setMessage(rs.getString("message"));
                a.setInterviewDate(rs.getDate("interview_date"));
                a.setPostId(rs.getInt("postid"));
                a.setUserId(rs.getInt("userid"));
                list.add(a);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void deleteApplication(int id) {
        String sql = "DELETE FROM application WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateApplication(int id, String status, String cvFile, String message, Date interviewDate) {
        String sql = "UPDATE application SET status=?, cv_file=?, message=?, interview_date=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setString(2, cvFile);
            ps.setString(3, message);
            ps.setDate(4, interviewDate);
            ps.setInt(5, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public String getCvFileById(int id) {
        String sql = "SELECT cv_file FROM application WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("cv_file");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean hasUserApplied(int userId) {
        String sql = "SELECT 1 FROM application WHERE userid = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next(); // true nếu đã tồn tại
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void insert(Application app) throws SQLException {
        String sql = "INSERT INTO application (applied_date, status, cv_file, message, interview_date, postid, userid) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDate(1, app.getAppliedDate());
            ps.setString(2, app.getStatus());
            ps.setString(3, app.getCvFile());
            ps.setString(4, app.getMessage());
            ps.setDate(5, app.getInterviewDate());
            ps.setInt(6, app.getPostId());
            ps.setInt(7, app.getUserId());
            ps.executeUpdate();
        }
    }

    // Lấy danh sách đơn theo Post (khi employee xem người nộp)
    public List<Application> getApplicationsByPost(int postId) {
        List<Application> list = new ArrayList<>();
        String sql = """
            SELECT a.*, u.fullName, u.email, u.mobile
            FROM application a
            JOIN [user] u ON a.userid = u.id
            WHERE a.postid = ?
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, postId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Application a = new Application();
                a.setId(rs.getInt("id"));
                a.setAppliedDate(rs.getDate("applied_date"));
                a.setStatus(rs.getString("status"));
                a.setCvFile(rs.getString("cv_file"));
                a.setMessage(rs.getString("message"));
                a.setInterviewDate(rs.getDate("interview_date"));
                a.setPostId(rs.getInt("postid"));
                a.setUserId(rs.getInt("userid"));

                // tạo User
                User u = new User();
                u.setId(rs.getInt("userid"));
                u.setFullName(rs.getString("fullName")); // cần join bảng user trong query
                u.setEmail(rs.getString("email"));
                u.setMobile(rs.getString("mobile"));
                a.setUser(u);

                list.add(a);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
// Cập nhật trạng thái đơn

    public void updateStatus(int applicationId, String newStatus) {
        String sql = "UPDATE application SET status = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, newStatus);
            ps.setInt(2, applicationId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
