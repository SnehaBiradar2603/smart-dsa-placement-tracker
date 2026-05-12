package com.sneha.dsatracker.controller;

import com.sneha.dsatracker.entity.Question;
import com.sneha.dsatracker.enums.Status;
import com.sneha.dsatracker.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.sneha.dsatracker.dto.AnalyticsResponse;
import com.sneha.dsatracker.enums.Difficulty;
import com.sneha.dsatracker.dto.DashboardResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.servlet.view.RedirectView;
import org.springframework.web.servlet.view.RedirectView;
import jakarta.servlet.http.HttpSession;
import com.sneha.dsatracker.entity.User;

import java.util.List;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @PostMapping
    public Question addQuestion(

            @RequestBody Question question,

            @RequestHeader("Authorization")
            String token
    ) {

        return questionService.addQuestion(
                question,
                token
        );
    }

    @GetMapping
    public List<Question> getAllQuestions(

            @RequestHeader("Authorization")
            String token
    ) {

        return questionService.getAllQuestions(
                token
        );
    }

    @PutMapping("/{id}")
    public Question updateQuestionStatus(
            @PathVariable Long id,
            @RequestParam Status status
    ) {

        return questionService.updateQuestionStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public String deleteQuestion(@PathVariable Long id) {

        return questionService.deleteQuestion(id);
    }

    @GetMapping("/topic/{topic}")
    public List<Question> getQuestionsByTopic(
            @PathVariable String topic
    ) {

        return questionService.getQuestionsByTopic(topic);
    }

    @GetMapping("/topic/{topic}/solved")
    public List<Question> getSolvedQuestionsByTopic(
            @PathVariable String topic
    ) {

        return questionService.getSolvedQuestionsByTopic(topic);
    }

    @GetMapping("/progress/{topic}")
    public double getTopicProgress(
            @PathVariable String topic
    ) {

        return questionService.getTopicProgress(topic);
    }

    @GetMapping("/analytics/{topic}")
    public AnalyticsResponse getTopicAnalytics(
            @PathVariable String topic
    ) {

        return questionService.getTopicAnalytics(topic);
    }

    @GetMapping("/difficulty/{difficulty}")
    public List<Question> getQuestionsByDifficulty(
            @PathVariable Difficulty difficulty
    ) {

        return questionService.getQuestionsByDifficulty(
                difficulty
        );
    }

    @GetMapping("/platform/{platform}")
    public List<Question> getQuestionsByPlatform(
            @PathVariable String platform
    ) {

        return questionService.getQuestionsByPlatform(
                platform
        );
    }

    @GetMapping("/filter")
    public List<Question> getQuestionsByDifficultyAndStatus(

            @RequestParam Difficulty difficulty,
            @RequestParam Status status
    ) {

        return questionService
                .getQuestionsByDifficultyAndStatus(
                        difficulty,
                        status
                );
    }

    @GetMapping("/dashboard")
    public DashboardResponse getDashboardSummary() {

        return questionService.getDashboardSummary();
    }

    @GetMapping("/sort/{field}")
    public List<Question> getQuestionsSorted(
            @PathVariable String field
    ) {

        return questionService.getQuestionsSorted(field);
    }

    @PostMapping("/save-question")
    public RedirectView saveQuestionFromUI(

            Question question,

            HttpSession session
    ) {

        User user =
                (User) session.getAttribute(
                        "loggedInUser"
                );

        question.setUser(user);

        questionService.addQuestion(
                question
        );

        return new RedirectView(
                "/questions-page"
        );
    }

    @GetMapping("/delete/{id}")
    public RedirectView deleteQuestionFromUI(
            @PathVariable Long id
    ) {

        questionService.deleteQuestion(id);

        return new RedirectView(
                "/questions-page"
        );
    }

    @GetMapping("/solve/{id}")
    public RedirectView markQuestionSolved(
            @PathVariable Long id
    ) {

        questionService.updateQuestionStatus(
                id,
                Status.SOLVED
        );

        return new RedirectView(
                "/questions-page"
        );
    }
}