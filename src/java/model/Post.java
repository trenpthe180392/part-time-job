package model;

import java.sql.Date;

public class Post {

    private int id;
    private String thumbnail;
    private String description;
    private String status; // đổi int -> String
    private Date updateDate;
    private User user;
    private Job job;
    private JobCategory category;

    public Post() {
    }

    public Post(int id, String thumbnail, String description, String status, Date updateDate,
            User user, Job job, JobCategory category) {
        this.id = id;
        this.thumbnail = thumbnail;
        this.description = description;
        this.status = status;
        this.updateDate = updateDate;
        this.user = user;
        this.job = job;
        this.category = category;
    }

    public Post(String thumbnail, String description, String status, Date updateDate,
            User user, Job job, JobCategory category) {
        this.thumbnail = thumbnail;
        this.description = description;
        this.status = status;
        this.updateDate = updateDate;
        this.user = user;
        this.job = job;
        this.category = category;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public JobCategory getCategory() {
        return category;
    }

    public void setCategory(JobCategory category) {
        this.category = category;
    }

    public boolean isActive() {
        return "Published".equals(this.status); // "Published" = bài viết đang hoạt động
    }

    @Override
    public String toString() {
        return "Post{"
                + "id=" + id
                + ", thumbnail='" + thumbnail + '\''
                + ", description='" + description + '\''
                + ", status='" + status + '\''
                + ", updateDate=" + updateDate
                + ", user=" + (user != null ? user.getFullName() : "null")
                + ", job=" + (job != null ? job.getTitle() : "null")
                + ", category=" + (category != null ? category.getName() : "null")
                + '}';
    }
}
