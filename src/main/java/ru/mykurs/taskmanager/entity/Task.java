package ru.mykurs.taskmanager.entity;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(length = 500)
    private String description;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @Column(nullable = false)
    private String volume;

    @Column(name = "estimated_days")
    private Integer estimatedDays;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public Task() {}

    // Конструктор для простых задач (без estimatedDays)
    public Task(String title, String description, LocalDate dueDate, String volume) {
        this(title, description, dueDate, volume, null);
    }

    // Конструктор для всех задач
    public Task(String title, String description, LocalDate dueDate, String volume, Integer estimatedDays) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.volume = volume;
        this.estimatedDays = estimatedDays;
    }

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public String getVolume() { return volume; }
    public void setVolume(String volume) { this.volume = volume; }
    public Integer getEstimatedDays() { return estimatedDays; }
    public void setEstimatedDays(Integer estimatedDays) { this.estimatedDays = estimatedDays; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}