package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.User;

public class UserDAO extends DBContext {

    // LOGIN
    public User login(String email, String password) {
        String sql = "SELECT * FROM [user] WHERE email = ? AND password = ?";
        try {
            Connection conn = connection;
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setFullName(rs.getString("fullName"));
                u.setGender(rs.getString("gender"));
                u.setEmail(rs.getString("email"));
                u.setMobile(rs.getString("mobile"));
                u.setPassword(rs.getString("password"));
                u.setAvatar(rs.getString("avatar"));
                u.setCreatedAt(rs.getTime("createdAt"));
                u.setRoleId(rs.getInt("roleid"));
                u.setJobId(rs.getInt("jobid"));
                return u;
            }

        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
        }
        return null;
    }

    public boolean register(User user) {
        String sql = "INSERT INTO Users (fullName, gender, email, mobile, password, avatar, roleId) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, user.getFullName());
            ps.setString(2, user.getGender());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getMobile());
            ps.setString(5, user.getPassword());
            ps.setString(6, user.getAvatar());
            ps.setInt(7, user.getRoleId());
            int result = ps.executeUpdate();
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public User getUserByEmail(String email) {
        String sql = "SELECT * FROM [user] WHERE email = ?";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, email);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                User user = new User(); // constructor mặc định
                user.setId(rs.getInt("id"));
                user.setFullName(rs.getString("fullName"));
                user.setGender(rs.getString("gender"));
                user.setEmail(rs.getString("email"));
                user.setMobile(rs.getString("mobile"));
                user.setPassword(rs.getString("password"));
                user.setAvatar(rs.getString("avatar"));
                user.setRoleId(rs.getInt("roleid"));
                return user;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean insertUser(User user) {
        String sql = "INSERT INTO [user] (fullName, gender, email, mobile, password, avatar, roleid) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, user.getFullName());
            st.setString(2, user.getGender());
            st.setString(3, user.getEmail());
            st.setString(4, user.getMobile());
            st.setString(5, user.getPassword());
            st.setString(6, user.getAvatar());
            st.setInt(7, user.getRoleId());
            st.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM [user]";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                users.add(mapResultSetToUser(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return users;
    }

    // Hàm tiện ích map ResultSet -> User
    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        User u = new User();
        u.setId(rs.getInt("id"));
        u.setFullName(rs.getString("fullName"));
        u.setGender(rs.getString("gender"));
        u.setEmail(rs.getString("email"));
        u.setMobile(rs.getString("mobile"));
        u.setPassword(rs.getString("password"));
        u.setAvatar(rs.getString("avatar"));
        u.setCreatedAt(rs.getTime("createdAt"));
        u.setRoleId(rs.getInt("roleId"));
        u.setJobId(rs.getInt("jobId"));
        return u;
    }

    public boolean deleteUser(int id) {
        String sql = "DELETE FROM [user] WHERE id = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public User getUserById(int id) {
        // SQL: bảng [user] trong database
        String sql = "SELECT * FROM [user] WHERE id = ?";

        // Try-with-resources để tự động đóng PreparedStatement và ResultSet
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setId(rs.getInt("id"));
                    user.setFullName(rs.getString("fullName"));
                    user.setGender(rs.getString("gender"));
                    user.setEmail(rs.getString("email"));
                    user.setMobile(rs.getString("mobile"));
                    user.setPassword(rs.getString("password")); // chỉ lưu, không hiển thị ra JSP
                    user.setAvatar(rs.getString("avatar"));
                    user.setCreatedAt(rs.getTime("createdAt")); // có thể đổi sang Timestamp nếu cần
                    user.setRoleId(rs.getInt("roleid"));
                    user.setJobId(rs.getInt("jobid"));
                    return user;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error in getUserById: " + e.getMessage());
            e.printStackTrace();
        }

        // Nếu không tìm thấy user hoặc có lỗi
        return null;
    }

}
