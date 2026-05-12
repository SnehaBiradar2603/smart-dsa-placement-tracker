package com.sneha.dsatracker.entity;

import jakarta.persistence.*;

@Entity
public class DailyGoal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int targetQuestions;

    private int completedQuestions;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    public DailyGoal() {
    }

    public DailyGoal(
            Long id,
            int targetQuestions,
            int completedQuestions,
            User user
    ) {
        this.id = id;
        this.targetQuestions = targetQuestions;
        this.completedQuestions = completedQuestions;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getTargetQuestions() {
        return targetQuestions;
    }

    public void setTargetQuestions(int targetQuestions) {
        this.targetQuestions = targetQuestions;
    }

    public int getCompletedQuestions() {
        return completedQuestions;
    }

    public void setCompletedQuestions(int completedQuestions) {
        this.completedQuestions = completedQuestions;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}