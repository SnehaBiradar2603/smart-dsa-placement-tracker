package com.sneha.dsatracker.service;

import com.sneha.dsatracker.dto.AnalyticsResponse;
import com.sneha.dsatracker.entity.Question;
import com.sneha.dsatracker.enums.Difficulty;
import com.sneha.dsatracker.enums.Status;
import com.sneha.dsatracker.dto.DashboardResponse;
import org.springframework.data.domain.Sort;
import com.sneha.dsatracker.entity.User;

import java.util.List;

public interface QuestionService {

    Question addQuestion(
            Question question,
            String token
    );

    List<Question> getAllQuestions(
            String token
    );

    Question updateQuestionStatus(Long id, Status status);

    String deleteQuestion(Long id);

    List<Question> getQuestionsByTopic(String topic);

    List<Question> getSolvedQuestionsByTopic(String topic);

    double getTopicProgress(String topic);

    AnalyticsResponse getTopicAnalytics(String topic);

    List<Question> getQuestionsByDifficulty(
            Difficulty difficulty
    );

    List<Question> getQuestionsByPlatform(
            String platform
    );

    List<Question> getQuestionsByDifficultyAndStatus(
            Difficulty difficulty,
            Status status
    );

    DashboardResponse getDashboardSummary();

    List<Question> getQuestionsSorted(String field);

    Question addQuestion(
            Question question
    );

    List<Question> searchQuestions(
            String keyword
    );

    List<Question> getQuestionsByUser(
            User user
    );

    DashboardResponse getDashboardSummaryByUser(
            User user
    );

    List<Question> searchQuestionsByUser(

            User user,

            String keyword
    );

    List<Question> getQuestionsByUserAndDifficulty(

            User user,

            Difficulty difficulty
    );

    List<Question> getQuestionsSortedByUser(

            User user,

            String field
    );
}