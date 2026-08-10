package com.mindplace.controller;

import com.mindplace.model.*;
import com.mindplace.repository.LearningProgressRepository;
import com.mindplace.repository.QuizAttemptRepository;
import com.mindplace.service.PalaceService;
import com.mindplace.service.ProgressService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@Controller
public class ProgressController {

    @Autowired
    private ProgressService progressService;

    @Autowired
    private PalaceService palaceService;

    @Autowired
    private QuizAttemptRepository quizAttemptRepository;

    @Autowired
    private LearningProgressRepository learningProgressRepository;

    @GetMapping("/progress")
    public String showProgressPage(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        Map<String, Object> stats = progressService.getDashboardStats(user.getId());
        List<Palace> palaces = palaceService.getPalacesByUserId(user.getId());
        List<QuizAttempt> attempts = quizAttemptRepository.findByUserId(user.getId());
        List<LearningProgress> progressRecords = learningProgressRepository.findByUserId(user.getId());

        model.addAttribute("stats", stats);
        model.addAttribute("palaces", palaces);
        model.addAttribute("attempts", attempts);
        model.addAttribute("progressRecords", progressRecords);
        model.addAttribute("user", user);

        return "progress";
    }
}
