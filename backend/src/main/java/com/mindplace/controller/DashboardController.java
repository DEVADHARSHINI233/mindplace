package com.mindplace.controller;

import com.mindplace.model.Place;
import com.mindplace.model.User;
import com.mindplace.service.PlaceService;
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
    private PlaceService placeService;

    @GetMapping("/dashboard")
    public String showDashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        Map<String, Object> stats = progressService.getDashboardStats(user.getId());
        List<Place> places = placeService.getPlacesByUserId(user.getId());

        model.addAttribute("user", user);
        model.addAttribute("stats", stats);
        model.addAttribute("places", places);

        return "dashboard";
    }
}
