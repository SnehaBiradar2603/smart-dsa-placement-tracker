package com.sneha.dsatracker.repository;

import com.sneha.dsatracker.entity.Question;
import com.sneha.dsatracker.enums.Difficulty;
import com.sneha.dsatracker.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sneha.dsatracker.entity.User;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByTopic(String topic);

    List<Question> findByStatus(Status status);

    List<Question> findByTopicAndStatus(String topic, Status status);

    long countByTopic(String topic);

    long countByTopicAndStatus(String topic, Status status);

    List<Question> findByDifficulty(Difficulty difficulty);

    List<Question> findByPlatform(String platform);

    List<Question> findByDifficultyAndStatus(
            Difficulty difficulty,
            Status status
    );

    long countByStatus(Status status);

    long countByDifficulty(Difficulty difficulty);

    List<Question> findByUser(User user);

    List<Question> findByTitleContainingIgnoreCase(
            String title
    );

    long countByUser(User user);

    long countByUserAndStatus(
            User user,
            Status status
    );

    List<Question>
    findByUserAndTitleContainingIgnoreCase(

            User user,

            String title
    );

    List<Question> findByUserAndDifficulty(

            User user,

            Difficulty difficulty
    );

}