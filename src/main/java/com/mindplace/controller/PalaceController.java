package com.mindplace.controller;

import com.mindplace.model.Palace;
import com.mindplace.model.User;
import com.mindplace.service.PalaceService;
import com.mindplace.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
public class PalaceController {

    @Autowired
    private PalaceService palaceService;

    @Autowired
    private UserService userService;

    @GetMapping("/palace/create")
    public String showCreatePage(@RequestParam(value = "error", required = false) String error, Model model) {
        if (error != null) {
            model.addAttribute("error", error);
        }
        return "create-palace";
    }

    @PostMapping("/palace/create")
    public String createPalace(@RequestParam("topicName") String topicName,
                               @RequestParam(value = "studyMaterial", required = false) String studyMaterial,
                               @RequestParam(value = "fileUpload", required = false) MultipartFile fileUpload,
                               HttpSession session,
                               Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        if (topicName == null || topicName.trim().isEmpty()) {
            return "redirect:/palace/create?error=Please enter a topic.";
        }

        StringBuilder materialBuilder = new StringBuilder();
        if (studyMaterial != null) {
            materialBuilder.append(studyMaterial);
        }

        // Handle uploaded text file
        if (fileUpload != null && !fileUpload.isEmpty()) {
            try {
                String fileContent = new BufferedReader(new InputStreamReader(fileUpload.getInputStream()))
                        .lines().collect(Collectors.joining("\n"));
                materialBuilder.append("\n").append(fileContent);
            } catch (Exception e) {
                return "redirect:/palace/create?error=Failed to process uploaded file: " + e.getMessage();
            }
        }

        try {
            Palace palace = palaceService.generatePalace(topicName, materialBuilder.toString(), user.getId());
            return "redirect:/palace/view/" + palace.getId();
        } catch (Exception e) {
            model.addAttribute("error", "Unable to generate palace: " + e.getMessage());
            return "create-palace";
        }
    }

    @GetMapping("/palace/view/{id}")
    public String viewPalace(@PathVariable("id") Long id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        Optional<Palace> palaceOpt = palaceService.getPalaceById(id);
        if (palaceOpt.isEmpty()) {
            return "redirect:/dashboard?error=Palace not found.";
        }

        Palace palace = palaceOpt.get();
        // Check access control (palace must belong to user)
        if (!palace.getUser().getId().equals(user.getId())) {
            return "redirect:/dashboard?error=Access denied.";
        }

        model.addAttribute("palace", palace);
        model.addAttribute("user", user);
        return "palace";
    }

    @GetMapping("/demo")
    public String showDemo(HttpSession session) {
        User guest = userService.getOrCreateGuestUser();
        List<Palace> guestPalaces = palaceService.getPalacesByUserId(guest.getId());

        Palace demoPalace;
        if (guestPalaces.isEmpty()) {
            demoPalace = palaceService.createDemoPalaceForUser(guest);
        } else {
            demoPalace = guestPalaces.get(0);
        }

        // Set session user to guest to grant authentication
        session.setAttribute("user", guest);

        return "redirect:/palace/view/" + demoPalace.getId();
    }
}
