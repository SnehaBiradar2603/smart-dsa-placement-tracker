package com.sneha.dsatracker.controller;

import com.sneha.dsatracker.entity.DailyGoal;
import com.sneha.dsatracker.service.DailyGoalService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/goal")
public class DailyGoalController {

    @Autowired
    private DailyGoalService dailyGoalService;

    @PostMapping("/{target}")
    public DailyGoal setDailyGoal(

            @PathVariable int target,

            @RequestHeader("Authorization")
            String token
    ) {

        return dailyGoalService.setDailyGoal(
                target,
                token
        );
    }

    @GetMapping
    public DailyGoal getDailyGoal(

            @RequestHeader("Authorization")
            String token
    ) {

        return dailyGoalService.getDailyGoal(
                token
        );
    }
}