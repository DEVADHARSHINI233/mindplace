package com.mindplace.controller;

import com.mindplace.model.RevisionSchedule;
import com.mindplace.model.User;
import com.mindplace.service.RevisionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class RevisionController {

    @Autowired
    private RevisionService revisionService;

    @GetMapping("/revision")
    public String showRevisionPage(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        List<RevisionSchedule> needsRevision = revisionService.getSchedulesByUserIdAndStatus(user.getId(), "NEEDS_REVISION");
        List<RevisionSchedule> improving = revisionService.getSchedulesByUserIdAndStatus(user.getId(), "IMPROVING");
        List<RevisionSchedule> mastered = revisionService.getSchedulesByUserIdAndStatus(user.getId(), "MASTERED");

        model.addAttribute("needsRevision", needsRevision);
        model.addAttribute("improving", improving);
        model.addAttribute("mastered", mastered);
        model.addAttribute("user", user);

        return "revision";
    }
}
