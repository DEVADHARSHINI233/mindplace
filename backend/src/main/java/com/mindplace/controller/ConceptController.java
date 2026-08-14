package com.mindplace.controller;

import com.mindplace.model.Concept;
import com.mindplace.model.LearningProgress;
import com.mindplace.model.User;
import com.mindplace.repository.ConceptRepository;
import com.mindplace.repository.LearningProgressRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Controller
public class ConceptController {

    @Autowired
    private ConceptRepository conceptRepository;

    @Autowired
    private LearningProgressRepository learningProgressRepository;

    @GetMapping("/api/concept/{id}")
    @ResponseBody
    public ResponseEntity<?> getConceptDetails(@PathVariable("id") Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
        }

        return conceptRepository.findById(id)
                .map(concept -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", concept.getId());
                    map.put("name", concept.getName());
                    map.put("definition", concept.getDefinition());
                    map.put("memoryAnchor", concept.getMemoryAnchor());
                    map.put("memoryAnchorType", concept.getMemoryAnchorType());
                    map.put("memoryTrick", concept.getMemoryTrick());
                    map.put("realWorldExample", concept.getRealWorldExample());
                    map.put("operations", concept.getOperations());
                    map.put("difficulty", concept.getDifficulty());
                    map.put("imageUrl", concept.getImageUrl());

                    // Check if it is currently marked as learned
                    boolean learned = learningProgressRepository.findByUserIdAndConceptId(user.getId(), concept.getId())
                            .map(LearningProgress::isLearned)
                            .orElse(false);
                    map.put("learned", learned);

                    return ResponseEntity.ok(map);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/api/concept/{id}/learn")
    @ResponseBody
    public ResponseEntity<?> markConceptAsLearned(@PathVariable("id") Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
        }

        Concept concept = conceptRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Concept not found"));

        LearningProgress progress = learningProgressRepository.findByUserIdAndConceptId(user.getId(), concept.getId())
                .orElse(new LearningProgress(user, concept, false));

        progress.setLearned(true);
        progress.setLastStudied(LocalDateTime.now());
        learningProgressRepository.save(progress);

        return ResponseEntity.ok().build();
    }

    @GetMapping("/api/concept/image")
    public String getConceptImage(@org.springframework.web.bind.annotation.RequestParam("query") String query) {
        // Clean query: convert spaces/hyphens to comma tags for LoremFlickr search
        String searchTags = query.toLowerCase()
                                 .replaceAll("[^a-z0-9]", ",")
                                 .replaceAll(",+", ",");
        
        // Return redirect to LoremFlickr search endpoint
        return "redirect:https://loremflickr.com/600/400/" + searchTags;
    }
}
