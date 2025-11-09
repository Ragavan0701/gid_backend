package com.learning.Todo.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.FutureOrPresent;
import lombok.Data;

import java.util.Date;

@Data
@Entity
public class ToDo {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    @Column(unique = true)
    @NotNull(message = "Title cannot be null")
    @Size(min = 3, max = 100, message = "Title must be between 3 and 100 characters")
    private String title;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    @Column(columnDefinition = "TEXT")
    private String description;

    @ManyToOne(fetch =  FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;


    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    @NotNull(message = "Must enter")
    @FutureOrPresent(message = "Due date must be present or future")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dueDate;

    @Enumerated(EnumType.STRING)
    private Status status;

//    @Temporal(TemporalType.TIMESTAMP)
//    private Date completedAt;

    // Constructor with fields
    public ToDo(String title, String description, Date dueDate) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    // No-arg constructor required by JPA
    public ToDo() {}

    // Set default values before persisting
    @PrePersist
    public void prePersist() {
        this.createdAt = new Date();
        if (this.status == null) {
            this.status = Status.Pending;
        }
    }

    // Update completedAt when status changes
//    @PostUpdate
//    public void postUpdate() {
//        if (this.status == Status.Completed) {
//            this.completedAt = new Date();
//        }
//    }

    // toString for debugging/logging
    @Override
    public String toString() {
        return "ToDo{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", createdAt=" + createdAt +
                ", dueDate=" + dueDate +
                ", status=" + status +

                '}';
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setTitle(String title) {
        this.title=title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDue_date(Date dueDate) {
        this.dueDate = dueDate;
    }
}
