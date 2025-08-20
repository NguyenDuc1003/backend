package com.example.backend.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "jobs")
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long jobId;
    private String jobName;
    private String title;//tiêu đề công việc;
    private String description;//mô tả cho công việc
    private String status;//trạng thái công việc
    private String priority;//ưu tiên công việc
    private LocalDate dueDate;//ngày hoàn thành công việc
    private LocalDate startDate;//ngày bắt đầu công việc
    private LocalDate createdDate;//ngày tạo công việc
    private LocalDate updatedDate;//ngày cập nhật công việc
    private LocalDateTime estimatedHours;//thời gian ước tính hoàn thành công việc
    private LocalDateTime actualHours;//thời gian thực tế hoàn thành công việc
    private BigDecimal position;//vị trí công việc kéo thả để cho ưu tiên công việc
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_group_id")
    private JobGroup jobGroup;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User assignee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="project_id")
    private Project project;

    @OneToMany(mappedBy = "job", fetch = FetchType.LAZY)
    private List<JobTimeLine> jobTimeLines = new ArrayList<>();
    
    @OneToMany(mappedBy = "job", fetch = FetchType.LAZY)
    private List<JobUser> jobUsers = new ArrayList<>();

    // Constructors
    public Job() {}

    public Job(String jobName, String title, String description, String status, String priority, LocalDate dueDate,
               LocalDate startDate, LocalDateTime estimatedHours, BigDecimal position,
               JobGroup jobGroup, User assignee, Project project) {
        this.jobName = jobName;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.dueDate = dueDate;
        this.startDate = startDate;
        this.estimatedHours = estimatedHours;
        this.position = position;
        this.jobGroup = jobGroup;
        this.assignee = assignee;
        this.project = project;
        this.createdDate = LocalDate.now();
        this.updatedDate = LocalDate.now();
    }

    // Getters and Setters
    public Long getJobId() {
        return jobId;
    }

    public void setJobId(Long jobId) {
        this.jobId = jobId;
    }

    public String getJobName() {
        return jobName;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDate getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDate updatedDate) {
        this.updatedDate = updatedDate;
    }

    public LocalDateTime getEstimatedHours() {
        return estimatedHours;
    }

    public void setEstimatedHours(LocalDateTime estimatedHours) {
        this.estimatedHours = estimatedHours;
    }

    public LocalDateTime getActualHours() {
        return actualHours;
    }

    public void setActualHours(LocalDateTime actualHours) {
        this.actualHours = actualHours;
    }

    public BigDecimal getPosition() {
        return position;
    }

    public void setPosition(BigDecimal position) {
        this.position = position;
    }

    public JobGroup getJobGroup() {
        return jobGroup;
    }

    public void setJobGroup(JobGroup jobGroup) {
        this.jobGroup = jobGroup;
    }

    public User getAssignee() {
        return assignee;
    }

    public void setAssignee(User assignee) {
        this.assignee = assignee;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public List<JobTimeLine> getJobTimeLines() {
        return jobTimeLines;
    }

    public void setJobTimeLines(List<JobTimeLine> jobTimeLines) {
        this.jobTimeLines = jobTimeLines;
    }

    public List<JobUser> getJobUsers() {
        return jobUsers;
    }

    public void setJobUsers(List<JobUser> jobUsers) {
        this.jobUsers = jobUsers;
    }
}
