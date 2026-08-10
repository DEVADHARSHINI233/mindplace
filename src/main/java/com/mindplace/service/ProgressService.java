package com.mindplace.service;

import com.mindplace.model.QuizAttempt;
import com.mindplace.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProgressService {

    @Autowired
    private PalaceRepository palaceRepository;

    @Autowired
    private LearningProgressRepository learningProgressRepository;

    @Autowired
    private QuizAttemptRepository quizAttemptRepository;

    public Map<String, Object> getDashboardStats(Long userId) {
        Map<String, Object> stats = new HashMap<>();

        long totalPalaces = palaceRepository.findByUserId(userId).size();
        long conceptsLearned = learningProgressRepository.countByUserIdAndIsLearned(userId, true);
        List<QuizAttempt> attempts = quizAttemptRepository.findByUserId(userId);
        long quizzesCompleted = attempts.size();

        double averageScore = 0.0;
        if (quizzesCompleted > 0) {
            double totalScore = attempts.stream().mapToDouble(QuizAttempt::getPercentage).sum();
            averageScore = Math.round((totalScore / quizzesCompleted) * 10.0) / 10.0;
        }

        int streak = calculateStreak(attempts);

        stats.put("totalPalaces", totalPalaces);
        stats.put("conceptsLearned", conceptsLearned);
        stats.put("quizzesCompleted", quizzesCompleted);
        stats.put("averageScore", averageScore);
        stats.put("streak", streak);

        return stats;
    }

    private int calculateStreak(List<QuizAttempt> attempts) {
        if (attempts == null || attempts.isEmpty()) {
            return 0;
        }

        // Get unique sorted dates of attempts
        Set<LocalDate> dates = attempts.stream()
                .map(attempt -> attempt.getAttemptDate().toLocalDate())
                .collect(Collectors.toCollection(TreeSet::new));

        int streak = 0;
        LocalDate today = LocalDate.now();
        LocalDate checkDate = today;

        // If the user hasn't attempted a quiz today, check starting from yesterday
        if (!dates.contains(today)) {
            checkDate = today.minusDays(1);
        }

        // Count consecutive days backward
        while (dates.contains(checkDate)) {
            streak++;
            checkDate = checkDate.minusDays(1);
        }

        // If they did quizzes but not today or yesterday, they have no current streak
        return streak;
    }
}
