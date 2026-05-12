package com.sneha.dsatracker.controller;

import com.sneha.dsatracker.dto.DashboardResponse;
import com.sneha.dsatracker.entity.DailyGoal;
import com.sneha.dsatracker.entity.Question;
import com.sneha.dsatracker.service.DailyGoalService;
import com.sneha.dsatracker.service.QuestionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.sneha.dsatracker.enums.Difficulty;
import com.sneha.dsatracker.entity.User;
import com.sneha.dsatracker.repository.UserRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;

import java.util.List;

@Controller
public class PageController {

    @Autowired
    private QuestionService questionService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DailyGoalService dailyGoalService;

    @GetMapping("/login-page")
    public String loginPage() {

        return "login";
    }

    @PostMapping("/perform-login")
    public String performLogin(

            @RequestParam String email,

            @RequestParam String password,

            HttpSession session,

            Model model
    ) {

        User user =
                userRepository.findByEmail(
                        email
                );

        if (user != null) {

            session.setAttribute(
                    "loggedInUser",
                    user
            );

            return "redirect:/dashboard-page";
        }

        model.addAttribute(
                "error",
                "Invalid Credentials"
        );

        return "login";
    }

    @GetMapping("/register-page")
    public String registerPage() {

        return "register";
    }

    @PostMapping("/perform-register")
    public String performRegister(

            User user
    ) {

        userRepository.save(user);

        return "redirect:/login-page";
    }

    @GetMapping("/dashboard-page")
    public String dashboardPage(

            HttpSession session,

            Model model
    ) {

        User user =
                (User) session.getAttribute(
                        "loggedInUser"
                );

        DashboardResponse dashboard =
                questionService
                        .getDashboardSummaryByUser(
                                user
                        );

        model.addAttribute(
                "solved",
                dashboard.getSolvedQuestions()
        );

        model.addAttribute(
                "total",
                dashboard.getTotalQuestions()
        );

        model.addAttribute(
                "progress",
                dashboard.getProgress()
        );

        return "dashboard";
    }

    @GetMapping("/questions-page")
    public String questionsPage(

            HttpSession session,

            Model model
    ) {

        User user =
                (User) session.getAttribute(
                        "loggedInUser"
                );

        List<Question> questions =
                questionService
                        .getQuestionsByUser(
                                user
                        );

        model.addAttribute(
                "questions",
                questions
        );

        return "questions";
    }

    @GetMapping("/add-question-page")
    public String addQuestionPage() {

        return "add-question";
    }

    @GetMapping("/search")
    public String searchQuestions(

            @RequestParam String keyword,

            HttpSession session,

            Model model
    ) {

        User user =
                (User) session.getAttribute(
                        "loggedInUser"
                );

        List<Question> questions =
                questionService
                        .searchQuestionsByUser(

                                user,

                                keyword
                        );

        model.addAttribute(
                "questions",
                questions
        );

        return "questions";
    }

    @GetMapping("/filter-difficulty")
    public String filterByDifficulty(

            @RequestParam Difficulty difficulty,

            HttpSession session,

            Model model
    ) {

        User user =
                (User) session.getAttribute(
                        "loggedInUser"
                );

        List<Question> questions =
                questionService
                        .getQuestionsByUserAndDifficulty(

                                user,

                                difficulty
                        );

        model.addAttribute(
                "questions",
                questions
        );

        return "questions";
    }

    @GetMapping("/sort")
    public String sortQuestions(

            @RequestParam String field,

            HttpSession session,

            Model model
    ) {

        User user =
                (User) session.getAttribute(
                        "loggedInUser"
                );

        List<Question> questions =
                questionService
                        .getQuestionsSortedByUser(

                                user,

                                field
                        );

        model.addAttribute(
                "questions",
                questions
        );

        return "questions";
    }

    @GetMapping("/goal-page")
    public String goalPage(Model model) {

        DailyGoal goal =
                dailyGoalService.getAnyGoal();

        int target = 0;

        int completed = 0;

        if (goal != null) {

            target =
                    goal.getTargetQuestions();

            completed =
                    goal.getCompletedQuestions();
        }

        int remaining =
                target - completed;

        double progress = 0;

        if (target != 0) {

            progress =
                    ((double) completed
                            / target) * 100;
        }

        model.addAttribute(
                "target",
                target
        );

        model.addAttribute(
                "completed",
                completed
        );

        model.addAttribute(
                "remaining",
                remaining
        );

        model.addAttribute(
                "progress",
                progress
        );

        return "goal";
    }

    @GetMapping("/logout-page")
    public String logoutPage() {

        return "redirect:/login-page";
    }
}