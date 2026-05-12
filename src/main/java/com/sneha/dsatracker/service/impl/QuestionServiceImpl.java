package com.sneha.dsatracker.service.impl;

import com.sneha.dsatracker.dto.AnalyticsResponse;
import com.sneha.dsatracker.entity.Question;
import com.sneha.dsatracker.enums.Difficulty;
import com.sneha.dsatracker.enums.Status;
import com.sneha.dsatracker.repository.QuestionRepository;
import com.sneha.dsatracker.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sneha.dsatracker.dto.DashboardResponse;
import com.sneha.dsatracker.enums.Difficulty;
import org.springframework.data.domain.Sort;
import com.sneha.dsatracker.entity.User;
import com.sneha.dsatracker.repository.UserRepository;
import com.sneha.dsatracker.security.JwtUtil;
import com.sneha.dsatracker.entity.DailyGoal;
import com.sneha.dsatracker.repository.DailyGoalRepository;
import com.sneha.dsatracker.entity.User;

import java.util.List;
import java.util.Optional;

@Service
public class QuestionServiceImpl implements QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private DailyGoalRepository dailyGoalRepository;

    @Override
    public Question addQuestion(
            Question question,
            String token
    ) {

        token = token.substring(7);

        String email =
                jwtUtil.extractEmail(token);

        User user =
                userRepository.findByEmail(email);

        question.setUser(user);

        Question savedQuestion =
                questionRepository.save(question);

        if (question.getStatus() == Status.SOLVED) {

            DailyGoal dailyGoal =
                    dailyGoalRepository.findByUser(user);

            if (dailyGoal != null) {

                dailyGoal.setCompletedQuestions(

                        dailyGoal.getCompletedQuestions() + 1
                );

                dailyGoalRepository.save(dailyGoal);
            }
        }

        return savedQuestion;
    }

    @Override
    public List<Question> getAllQuestions(
            String token
    ) {

        token = token.substring(7);

        String email =
                jwtUtil.extractEmail(token);

        User user =
                userRepository.findByEmail(email);

        return questionRepository.findByUser(user);
    }

    @Override
    public Question updateQuestionStatus(Long id, Status status) {

        Optional<Question> optionalQuestion =
                questionRepository.findById(id);

        if (optionalQuestion.isPresent()) {

            Question question = optionalQuestion.get();

            question.setStatus(status);

            return questionRepository.save(question);
        }

        return null;
    }

    @Override
    public String deleteQuestion(Long id) {

        questionRepository.deleteById(id);

        return "Question Deleted Successfully";
    }

    @Override
    public List<Question> getQuestionsByTopic(String topic) {

        return questionRepository.findByTopic(topic);
    }

    @Override
    public List<Question> getSolvedQuestionsByTopic(String topic) {

        return questionRepository.findByTopicAndStatus(
                topic,
                Status.SOLVED
        );
    }

    @Override
    public double getTopicProgress(String topic) {

        List<Question> totalQuestions =
                questionRepository.findByTopic(topic);

        List<Question> solvedQuestions =
                questionRepository.findByTopicAndStatus(
                        topic,
                        Status.SOLVED
                );

        if (totalQuestions.isEmpty()) {
            return 0;
        }

        return ((double) solvedQuestions.size()
                / totalQuestions.size()) * 100;
    }

    @Override
    public AnalyticsResponse getTopicAnalytics(String topic) {

        long totalQuestions =
                questionRepository.countByTopic(topic);

        long solvedQuestions =
                questionRepository.countByTopicAndStatus(
                        topic,
                        Status.SOLVED
                );

        long unsolvedQuestions =
                totalQuestions - solvedQuestions;

        double progress = 0;

        if (totalQuestions != 0) {

            progress =
                    ((double) solvedQuestions
                            / totalQuestions) * 100;
        }

        return new AnalyticsResponse(
                totalQuestions,
                solvedQuestions,
                unsolvedQuestions,
                progress
        );
    }

    @Override
    public List<Question> getQuestionsByDifficulty(
            Difficulty difficulty
    ) {

        return questionRepository.findByDifficulty(
                difficulty
        );
    }

    @Override
    public List<Question> getQuestionsByPlatform(
            String platform
    ) {

        return questionRepository.findByPlatform(
                platform
        );
    }

    @Override
    public List<Question> getQuestionsByDifficultyAndStatus(
            Difficulty difficulty,
            Status status
    ) {

        return questionRepository.findByDifficultyAndStatus(
                difficulty,
                status
        );
    }

    @Override
    public DashboardResponse getDashboardSummary() {

        long totalQuestions =
                questionRepository.count();

        long solvedQuestions =
                questionRepository.countByStatus(
                        Status.SOLVED
                );

        long unsolvedQuestions =
                questionRepository.countByStatus(
                        Status.UNSOLVED
                );

        long easyQuestions =
                questionRepository.countByDifficulty(
                        Difficulty.EASY
                );

        long mediumQuestions =
                questionRepository.countByDifficulty(
                        Difficulty.MEDIUM
                );

        long hardQuestions =
                questionRepository.countByDifficulty(
                        Difficulty.HARD
                );

        double progress = 0;

        if (totalQuestions != 0) {

            progress =
                    ((double) solvedQuestions
                            / totalQuestions) * 100;
        }

        return new DashboardResponse(

                totalQuestions,

                solvedQuestions,

                unsolvedQuestions,

                easyQuestions,

                mediumQuestions,

                hardQuestions,

                progress
        );

    }

    @Override
    public List<Question> getQuestionsSorted(String field) {

        return questionRepository.findAll(
                Sort.by(Sort.Direction.ASC, field)
        );
    }

    @Override
    public Question addQuestion(
            Question question
    ) {

        return questionRepository.save(
                question
        );
    }

    @Override
    public List<Question> searchQuestions(
            String keyword
    ) {

        return questionRepository
                .findByTitleContainingIgnoreCase(
                        keyword
                );
    }

    @Override
    public List<Question> getQuestionsByUser(
            User user
    ) {

        return questionRepository
                .findByUser(user);
    }

    @Override
    public DashboardResponse getDashboardSummaryByUser(
            User user
    ) {

        long totalQuestions =
                questionRepository.countByUser(
                        user
                );

        long solvedQuestions =
                questionRepository
                        .countByUserAndStatus(
                                user,
                                Status.SOLVED
                        );

        long unsolvedQuestions =
                totalQuestions - solvedQuestions;

        double progress = 0;

        if (totalQuestions != 0) {

            progress =
                    ((double) solvedQuestions
                            / totalQuestions) * 100;
        }

        return new DashboardResponse(

                totalQuestions,

                solvedQuestions,

                unsolvedQuestions,

                0,

                0,

                0,

                progress
        );
    }

    @Override
    public List<Question> searchQuestionsByUser(

            User user,

            String keyword
    ) {

        return questionRepository
                .findByUserAndTitleContainingIgnoreCase(

                        user,

                        keyword
                );
    }

    @Override
    public List<Question>
    getQuestionsByUserAndDifficulty(

            User user,

            Difficulty difficulty
    ) {

        return questionRepository
                .findByUserAndDifficulty(

                        user,

                        difficulty
                );
    }

    @Override
    public List<Question>
    getQuestionsSortedByUser(

            User user,

            String field
    ) {

        return questionRepository
                .findByUser(user)
                .stream()
                .sorted((q1, q2) -> {

                    if (field.equals("title")) {

                        return q1.getTitle()
                                .compareToIgnoreCase(
                                        q2.getTitle()
                                );
                    }

                    if (field.equals("difficulty")) {

                        return q1.getDifficulty()
                                .compareTo(
                                        q2.getDifficulty()
                                );
                    }

                    return q1.getId()
                            .compareTo(
                                    q2.getId()
                            );
                })
                .toList();
    }
}