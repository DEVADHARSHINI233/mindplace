package com.mindplace.repository;

import com.mindplace.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByConceptId(Long conceptId);
}
