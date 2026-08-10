package com.mindplace.service;

import com.mindplace.model.*;
import com.mindplace.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private QuizAttemptRepository quizAttemptRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private PalaceRepository palaceRepository;

    @Autowired
    private LearningProgressRepository learningProgressRepository;

    @Autowired
    private RevisionScheduleRepository revisionScheduleRepository;

    @Transactional
    public QuizAttempt submitQuiz(User user, Long palaceId, Map<Long, String> answers) {
        Palace palace = palaceRepository.findById(palaceId)
                .orElseThrow(() -> new IllegalArgumentException("Palace not found"));

        int correctCount = 0;
        int totalQuestions = answers.size();

        // Track scores per concept to update spaced repetition revision status
        Map<Concept, Integer> conceptTotalQuestions = new HashMap<>();
        Map<Concept, Integer> conceptCorrectQuestions = new HashMap<>();

        for (Map.Entry<Long, String> entry : answers.entrySet()) {
            Long questionId = entry.getKey();
            String submittedAnswer = entry.getValue();

            Question question = questionRepository.findById(questionId)
                    .orElseThrow(() -> new IllegalArgumentException("Question not found: " + questionId));

            Concept concept = question.getConcept();
            conceptTotalQuestions.put(concept, conceptTotalQuestions.getOrDefault(concept, 0) + 1);

            boolean isCorrect = question.getCorrectAnswer().equalsIgnoreCase(submittedAnswer);
            if (isCorrect) {
                correctCount++;
                conceptCorrectQuestions.put(concept, conceptCorrectQuestions.getOrDefault(concept, 0) + 1);
            } else {
                conceptCorrectQuestions.putIfAbsent(concept, 0);
            }
        }

        double overallPercentage = totalQuestions > 0 ? Math.round(((double) correctCount / totalQuestions) * 100) : 0.0;
        QuizAttempt attempt = new QuizAttempt(user, palace, correctCount, totalQuestions, overallPercentage);
        quizAttemptRepository.save(attempt);

        // Update learning progress & revision schedule for each concept
        for (Concept concept : conceptTotalQuestions.keySet()) {
            int cTotal = conceptTotalQuestions.get(concept);
            int cCorrect = conceptCorrectQuestions.getOrDefault(concept, 0);
            double conceptPercentage = cTotal > 0 ? Math.round(((double) cCorrect / cTotal) * 100) : 0.0;

            // If they scored >= 80%, mark the concept as learned
            boolean markAsLearned = conceptPercentage >= 80.0;
            updateConceptProgress(user, concept, markAsLearned);

            // Update Spaced Repetition status
            updateRevisionSchedule(user, concept, conceptPercentage);
        }

        // Re-calculate the palace's aggregate completion percentage
        updatePalaceProgressPercentage(user, palace);

        return attempt;
    }

    private void updateConceptProgress(User user, Concept concept, boolean isLearned) {
        LearningProgress progress = learningProgressRepository.findByUserIdAndConceptId(user.getId(), concept.getId())
                .orElse(new LearningProgress(user, concept, false));
        
        // Only upgrade to learned or preserve learned state
        if (isLearned) {
            progress.setLearned(true);
        }
        progress.setLastStudied(LocalDateTime.now());
        learningProgressRepository.save(progress);
    }

    private void updateRevisionSchedule(User user, Concept concept, double score) {
        RevisionSchedule schedule = revisionScheduleRepository.findByUserIdAndConceptId(user.getId(), concept.getId())
                .orElse(new RevisionSchedule(user, concept, score, "NEEDS_REVISION"));

        schedule.setScore(score);
        schedule.setLastEvaluated(LocalDateTime.now());

        if (score < 60.0) {
            schedule.setStatus("NEEDS_REVISION");
        } else if (score < 80.0) {
            schedule.setStatus("IMPROVING");
        } else {
            schedule.setStatus("MASTERED");
        }

        revisionScheduleRepository.save(schedule);
    }

    private void updatePalaceProgressPercentage(User user, Palace palace) {
        List<Room> rooms = palace.getRooms();
        int totalConcepts = 0;
        int learnedConcepts = 0;

        for (Room r : rooms) {
            for (Concept c : r.getConcepts()) {
                totalConcepts++;
                Optional<LearningProgress> lpOpt = learningProgressRepository.findByUserIdAndConceptId(user.getId(), c.getId());
                if (lpOpt.isPresent() && lpOpt.get().isLearned()) {
                    learnedConcepts++;
                }
            }
        }

        double progress = totalConcepts > 0 ? ((double) learnedConcepts / totalConcepts) * 100 : 0.0;
        palace.setProgressPercentage(Math.round(progress * 10.0) / 10.0); // round to 1 decimal place
        palaceRepository.save(palace);
    }
}
