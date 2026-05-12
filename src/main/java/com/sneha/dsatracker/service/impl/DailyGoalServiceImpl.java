package com.sneha.dsatracker.service.impl;

import com.sneha.dsatracker.entity.DailyGoal;
import com.sneha.dsatracker.entity.User;
import com.sneha.dsatracker.repository.DailyGoalRepository;
import com.sneha.dsatracker.repository.UserRepository;
import com.sneha.dsatracker.security.JwtUtil;
import com.sneha.dsatracker.service.DailyGoalService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DailyGoalServiceImpl
        implements DailyGoalService {

    @Autowired
    private DailyGoalRepository dailyGoalRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public DailyGoal setDailyGoal(
            int targetQuestions,
            String token
    ) {

        token = token.substring(7);

        String email =
                jwtUtil.extractEmail(token);

        User user =
                userRepository.findByEmail(email);

        DailyGoal dailyGoal =
                dailyGoalRepository.findByUser(user);

        if (dailyGoal == null) {

            dailyGoal = new DailyGoal();
        }

        dailyGoal.setTargetQuestions(
                targetQuestions
        );

        dailyGoal.setCompletedQuestions(0);

        dailyGoal.setUser(user);

        return dailyGoalRepository.save(
                dailyGoal
        );
    }

    @Override
    public DailyGoal getDailyGoal(
            String token
    ) {

        token = token.substring(7);

        String email =
                jwtUtil.extractEmail(token);

        User user =
                userRepository.findByEmail(email);

        return dailyGoalRepository.findByUser(
                user
        );
    }

    @Override
    public DailyGoal getAnyGoal() {

        return dailyGoalRepository
                .findAll()
                .stream()
                .findFirst()
                .orElse(null);
    }
}