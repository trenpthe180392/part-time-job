package model;

import java.sql.Date;

public class Job {
    private int id;
    private String title;
    private String description;
    private String requirements;
    private double salary;
    private String location;
    private String workingHours;
    private Date createdAt;
    private Date updatedAt;
    private JobCategory jobCategory;

    public Job() {
    }

    public Job(int id, String title, String description, String requirements, double salary,
               String location, String workingHours, Date createdAt, Date updatedAt, JobCategory jobCategory) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.requirements = requirements;
        this.salary = salary;
        this.location = location;
        this.workingHours = workingHours;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.jobCategory = jobCategory;
    }

    // Constructor khi thêm mới (chưa có id)
    public Job(String title, String description, String requirements, double salary,
               String location, String workingHours, Date createdAt, Date updatedAt, JobCategory jobCategory) {
        this.title = title;
        this.description = description;
        this.requirements = requirements;
        this.salary = salary;
        this.location = location;
        this.workingHours = workingHours;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.jobCategory = jobCategory;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRequirements() {
        return requirements;
    }

    public void setRequirements(String requirements) {
        this.requirements = requirements;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(String workingHours) {
        this.workingHours = workingHours;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public JobCategory getJobCategory() {
        return jobCategory;
    }

    public void setJobCategory(JobCategory jobCategory) {
        this.jobCategory = jobCategory;
    }

    @Override
    public String toString() {
        return "Job{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", requirements='" + requirements + '\'' +
                ", salary=" + salary +
                ", location='" + location + '\'' +
                ", workingHours='" + workingHours + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", jobCategory=" + (jobCategory != null ? jobCategory.getName() : "null") +
                '}';
    }
}
