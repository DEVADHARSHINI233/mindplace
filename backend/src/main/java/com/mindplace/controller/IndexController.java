package com.mindplace.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    @GetMapping("/")
    public String showLandingPage(HttpSession session) {
        if (session != null && session.getAttribute("user") != null) {
            return "redirect:/dashboard";
        }
        return "index";
    }
}
