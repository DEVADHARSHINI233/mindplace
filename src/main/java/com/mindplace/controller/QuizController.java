package com.mindplace.controller;

import com.mindplace.model.*;
import com.mindplace.repository.PalaceRepository;
import com.mindplace.repository.QuizAttemptRepository;
import com.mindplace.service.QuizService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class QuizController {

    @Autowired
    private PalaceRepository palaceRepository;

    @Autowired
    private QuizService quizService;

    @Autowired
    private QuizAttemptRepository quizAttemptRepository;

    @GetMapping("/quiz/{palaceId}")
    public String startQuiz(@PathVariable("palaceId") Long palaceId, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        Palace palace = palaceRepository.findById(palaceId)
                .orElseThrow(() -> new IllegalArgumentException("Palace not found"));

        if (!palace.getUser().getId().equals(user.getId())) {
            return "redirect:/dashboard?error=Access denied.";
        }

        // Collect all questions across all rooms and concepts
        List<Question> questions = new ArrayList<>();
        for (Room room : palace.getRooms()) {
            for (Concept concept : room.getConcepts()) {
                questions.addAll(concept.getQuestions());
            }
        }

        // Shuffle questions for a dynamic quiz experience
        Collections.shuffle(questions);

        model.addAttribute("palace", palace);
        model.addAttribute("questions", questions);
        return "quiz";
    }

    @PostMapping("/quiz/{palaceId}/submit")
    public String submitQuiz(@PathVariable("palaceId") Long palaceId,
                             HttpServletRequest request,
                             HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        // Parse answers from inputs like question_1=A, question_2=B
        Map<Long, String> answers = new HashMap<>();
        Map<String, String[]> paramMap = request.getParameterMap();
        for (String key : paramMap.keySet()) {
            if (key.startsWith("question_")) {
                try {
                    Long questionId = Long.parseLong(key.substring(9));
                    String val = paramMap.get(key)[0];
                    answers.put(questionId, val);
                } catch (NumberFormatException e) {
                    // skip invalid numbers
                }
            }
        }

        QuizAttempt attempt = quizService.submitQuiz(user, palaceId, answers);
        return "redirect:/quiz/result/" + attempt.getId();
    }

    @GetMapping("/quiz/result/{attemptId}")
    public String viewQuizResult(@PathVariable("attemptId") Long attemptId, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        QuizAttempt attempt = quizAttemptRepository.findById(attemptId)
                .orElseThrow(() -> new IllegalArgumentException("Attempt not found"));

        if (!attempt.getUser().getId().equals(user.getId())) {
            return "redirect:/dashboard?error=Access denied.";
        }

        model.addAttribute("attempt", attempt);
        model.addAttribute("palace", attempt.getPalace());
        return "quiz-result"; // we'll merge result display into quiz-result.html or quiz.html
    }
}
