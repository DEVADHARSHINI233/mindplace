package com.mindplace.controller;

import com.mindplace.model.Place;
import com.mindplace.model.User;
import com.mindplace.service.PlaceService;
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
public class PlaceController {

    @Autowired
    private PlaceService placeService;

    @Autowired
    private UserService userService;

    @GetMapping("/place/create")
    public String showCreatePage(@RequestParam(value = "error", required = false) String error, Model model) {
        if (error != null) {
            model.addAttribute("error", error);
        }
        return "create-place";
    }

    @PostMapping("/place/create")
    public String createPlace(@RequestParam("topicName") String topicName,
                               @RequestParam(value = "studyMaterial", required = false) String studyMaterial,
                               @RequestParam(value = "fileUpload", required = false) MultipartFile fileUpload,
                               HttpSession session,
                               Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        if (topicName == null || topicName.trim().isEmpty()) {
            return "redirect:/place/create?error=Please enter a topic.";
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
                return "redirect:/place/create?error=Failed to process uploaded file: " + e.getMessage();
            }
        }

        try {
            Place place = placeService.generatePlace(topicName, materialBuilder.toString(), user.getId());
            return "redirect:/place/view/" + place.getId();
        } catch (Exception e) {
            model.addAttribute("error", "Unable to generate place: " + e.getMessage());
            return "create-place";
        }
    }

    @GetMapping("/place/view/{id}")
    public String viewPlace(@PathVariable("id") Long id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        Optional<Place> placeOpt = placeService.getPlaceById(id);
        if (placeOpt.isEmpty()) {
            return "redirect:/dashboard?error=Place not found.";
        }

        Place place = placeOpt.get();
        // Check access control (place must belong to user)
        if (!place.getUser().getId().equals(user.getId())) {
            return "redirect:/dashboard?error=Access denied.";
        }

        model.addAttribute("place", place);
        model.addAttribute("user", user);
        return "place";
    }

    @GetMapping("/demo")
    public String showDemo(HttpSession session) {
        User guest = userService.getOrCreateGuestUser();
        List<Place> guestPlaces = placeService.getPlacesByUserId(guest.getId());

        Place demoPlace;
        if (guestPlaces.isEmpty()) {
            demoPlace = placeService.createDemoPlaceForUser(guest);
        } else {
            demoPlace = guestPlaces.get(0);
        }

        // Set session user to guest to grant authentication
        session.setAttribute("user", guest);

        return "redirect:/place/view/" + demoPlace.getId();
    }

    @GetMapping("/api/place/{id}/image")
    public String getPlaceImage(@PathVariable("id") Long id) {
        Optional<Place> placeOpt = placeService.getPlaceById(id);
        if (placeOpt.isEmpty()) {
            return "redirect:https://loremflickr.com/800/450/education,technology";
        }
        
        String topicName = placeOpt.get().getTopicName().toLowerCase();
        if (topicName.contains("operating system") || topicName.contains("os")) {
            return "redirect:/assets/images/os_palace.jpg";
        }
        
        // Clean topic name into comma-separated search tags
        String topic = placeOpt.get().getTopicName().toLowerCase()
                                .replaceAll("[^a-z0-9]", ",")
                                .replaceAll(",+", ",");
        
        // Redirect to LoremFlickr featured endpoint for subject mapping
        return "redirect:https://loremflickr.com/800/450/" + topic + ",learning";
    }
}
