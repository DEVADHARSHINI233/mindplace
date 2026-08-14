package com.mindplace.repository;

import com.mindplace.model.Concept;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ConceptRepository extends JpaRepository<Concept, Long> {
    List<Concept> findByRoomId(Long roomId);
}
