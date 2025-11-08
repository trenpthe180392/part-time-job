/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Job;
import model.JobCategory;

/**
 *
 * @author Acer
 */
public class JobDAO extends DBContext {

    public List<String> getAllLocations() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT DISTINCT location FROM job WHERE location IS NOT NULL AND location <> ''";
        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString("location"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Job getJobById(int id) {
        String sql = "SELECT j.*, c.name AS category_name, c.description AS category_description "
                + "FROM job j "
                + "JOIN job_category c ON j.job_categoryid = c.id "
                + "WHERE j.id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    JobCategory category = new JobCategory(
                            rs.getInt("job_categoryid"),
                            rs.getString("category_name"),
                            rs.getString("category_description")
                    );

                    Job job = new Job(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("description"),
                            rs.getString("requirements"),
                            rs.getDouble("salary"),
                            rs.getString("location"),
                            rs.getString("working_hours"),
                            rs.getDate("created_at"),
                            rs.getDate("updated_at"),
                            category
                    );

                    return job;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Job> getAllJobs() {
        List<Job> list = new ArrayList<>();
        String sql = "SELECT j.*, c.id AS category_id, c.name AS category_name "
                + "FROM job j LEFT JOIN job_category c ON j.job_categoryid = c.id";
        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                JobCategory cat = new JobCategory();
                cat.setId(rs.getInt("category_id"));
                cat.setName(rs.getString("category_name"));

                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setTitle(rs.getString("title"));
                job.setLocation(rs.getString("location"));
                job.setSalary(rs.getDouble("salary"));
                job.setJobCategory(cat);

                list.add(job);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insertJob(Job job) {
        String sql = "INSERT INTO [job] (title, description, requirements, location, job_categoryid) "
                + "VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, job.getTitle());
            ps.setString(2, job.getDescription());
            ps.setString(3, job.getRequirements());
            ps.setString(4, job.getLocation());
            ps.setInt(5, job.getJobCategory().getId());

            int result = ps.executeUpdate();
            return result > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (ps != null) {
                    ps.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

}
