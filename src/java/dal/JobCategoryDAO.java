package dal;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.JobCategory;

public class JobCategoryDAO extends DBContext {

    public List<JobCategory> getAllCategories() {
        List<JobCategory> list = new ArrayList<>();
        String sql = "SELECT id, name, description FROM job_category";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new JobCategory(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("description")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
