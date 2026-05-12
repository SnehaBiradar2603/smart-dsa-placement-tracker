package com.sneha.dsatracker.repository;

import com.sneha.dsatracker.entity.DailyGoal;
import com.sneha.dsatracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DailyGoalRepository
        extends JpaRepository<DailyGoal, Long> {

    DailyGoal findByUser(User user);
}