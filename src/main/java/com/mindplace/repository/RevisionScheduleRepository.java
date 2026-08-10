package com.mindplace.repository;

import com.mindplace.model.RevisionSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RevisionScheduleRepository extends JpaRepository<RevisionSchedule, Long> {
    List<RevisionSchedule> findByUserId(Long userId);
    List<RevisionSchedule> findByUserIdAndStatus(Long userId, String status);
    Optional<RevisionSchedule> findByUserIdAndConceptId(Long userId, Long conceptId);
}
