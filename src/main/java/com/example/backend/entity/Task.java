package com.example.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "task")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String status;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @Column(name = "timeline_start")
    private LocalDate timelineStart;

    @Column(name = "timeline_end")
    private LocalDate timelineEnd;

    private String notes;

    // Quan hệ Many-to-One với Group
    @ManyToOne
    @JoinColumn(name = "group_id", nullable = false) // đây là foreign key trong bảng Task
    private Group group;

    // --- Constructors ---
    public Task() {}

    public Task(String name, String status, LocalDate dueDate,
                LocalDate timelineStart, LocalDate timelineEnd, String notes, Group group) {
        this.name = name;
        this.status = status;
        this.dueDate = dueDate;
        this.timelineStart = timelineStart;
        this.timelineEnd = timelineEnd;
        this.notes = notes;
        this.group = group;
    }

    // --- Getter/Setter ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public LocalDate getTimelineStart() { return timelineStart; }
    public void setTimelineStart(LocalDate timelineStart) { this.timelineStart = timelineStart; }

    public LocalDate getTimelineEnd() { return timelineEnd; }
    public void setTimelineEnd(LocalDate timelineEnd) { this.timelineEnd = timelineEnd; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Group getGroup() { return group; }
    public void setGroup(Group group) { this.group = group; }
}
