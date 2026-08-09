package com.ojx.controller;

import com.ojx.dto.SubmissionRequest;
import com.ojx.model.Submission;
import com.ojx.service.SubmissionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {

    private final SubmissionService submissionService;

    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    @PostMapping
    public ResponseEntity<Submission> submit(@Valid @RequestBody SubmissionRequest request, Authentication auth) {
        Submission result = submissionService.submit(auth.getName(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Submission> getById(@PathVariable String id) {
        return ResponseEntity.ok(submissionService.getById(id));
    }

    @GetMapping("/my")
    public ResponseEntity<List<Submission>> mySubmissions(Authentication auth) {
        return ResponseEntity.ok(submissionService.getMySubmissions(auth.getName()));
    }
}
