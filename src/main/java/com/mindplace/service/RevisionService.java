package com.mindplace.service;

import com.mindplace.model.RevisionSchedule;
import com.mindplace.repository.RevisionScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RevisionService {

    @Autowired
    private RevisionScheduleRepository revisionScheduleRepository;

    public List<RevisionSchedule> getSchedulesByUserId(Long userId) {
        return revisionScheduleRepository.findByUserId(userId);
    }

    public List<RevisionSchedule> getSchedulesByUserIdAndStatus(Long userId, String status) {
        return revisionScheduleRepository.findByUserIdAndStatus(userId, status);
    }
}
