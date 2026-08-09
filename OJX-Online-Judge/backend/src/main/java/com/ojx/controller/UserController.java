package com.ojx.controller;

import com.ojx.model.User;
import com.ojx.service.SubmissionService;
import com.ojx.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final SubmissionService submissionService;

    public UserController(UserService userService, SubmissionService submissionService) {
        this.userService = userService;
        this.submissionService = submissionService;
    }

    @GetMapping("/me")
    public User me(Authentication auth) {
        return userService.getById(auth.getName());
    }

    @GetMapping("/{id}/stats")
    public Map<String, Object> stats(@PathVariable String id) {
        User user = userService.getById(id);
        double acceptanceRate = user.getTotalSubmissions() == 0 ? 0
                : (user.getAcceptedSubmissions() * 100.0) / user.getTotalSubmissions();

        return Map.of(
                "problemsSolved", user.getSolvedProblems().size(),
                "totalSubmissions", user.getTotalSubmissions(),
                "acceptedSubmissions", user.getAcceptedSubmissions(),
                "acceptanceRate", Math.round(acceptanceRate * 100.0) / 100.0
        );
    }

    @GetMapping("/{id}/submissions")
    public Object submissions(@PathVariable String id) {
        return submissionService.getMySubmissions(id);
    }
}
