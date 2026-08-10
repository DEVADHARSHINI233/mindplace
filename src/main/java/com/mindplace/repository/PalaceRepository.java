package com.mindplace.repository;

import com.mindplace.model.Palace;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PalaceRepository extends JpaRepository<Palace, Long> {
    List<Palace> findByUserId(Long userId);
}
