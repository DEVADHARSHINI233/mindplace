package com.mindplace.repository;

import com.mindplace.model.LearningProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface LearningProgressRepository extends JpaRepository<LearningProgress, Long> {
    List<LearningProgress> findByUserId(Long userId);
    Optional<LearningProgress> findByUserIdAndConceptId(Long userId, Long conceptId);
    long countByUserIdAndIsLearned(Long userId, boolean isLearned);
}
