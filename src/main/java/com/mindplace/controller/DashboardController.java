package com.mindplace.controller;

import com.mindplace.model.Palace;
import com.mindplace.model.User;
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
public class DashboardController {

    @Autowired
    private ProgressService progressService;

    @Autowired
    private PalaceService palaceService;

    @GetMapping("/dashboard")
    public String showDashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        Map<String, Object> stats = progressService.getDashboardStats(user.getId());
        List<Palace> palaces = palaceService.getPalacesByUserId(user.getId());

        model.addAttribute("user", user);
        model.addAttribute("stats", stats);
        model.addAttribute("palaces", palaces);

        return "dashboard";
    }
}
