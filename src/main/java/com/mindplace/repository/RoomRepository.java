package com.mindplace.repository;

import com.mindplace.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByPalaceId(Long palaceId);
}
