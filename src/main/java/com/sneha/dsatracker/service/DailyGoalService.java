package com.sneha.dsatracker.service;

import com.sneha.dsatracker.entity.DailyGoal;

public interface DailyGoalService {

    DailyGoal setDailyGoal(
            int targetQuestions,
            String token
    );

    DailyGoal getDailyGoal(
            String token
    );

    DailyGoal getAnyGoal();
}