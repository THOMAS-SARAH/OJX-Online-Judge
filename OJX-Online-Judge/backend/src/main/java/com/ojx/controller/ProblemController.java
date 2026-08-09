package com.ojx.controller;

import com.ojx.model.Problem;
import com.ojx.service.ProblemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/problems")
public class ProblemController {

    private final ProblemService problemService;

    public ProblemController(ProblemService problemService) {
        this.problemService = problemService;
    }

    @GetMapping
    public ResponseEntity<List<Problem>> getAll(
            @RequestParam(required = false) String difficulty,
            @RequestParam(required = false) String tag,
            @RequestParam(required = false) String search) {
        return ResponseEntity.ok(problemService.getAll(difficulty, tag, search));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Problem> getById(@PathVariable String id) {
        return ResponseEntity.ok(problemService.getByIdPublic(id));
    }

    @PostMapping
    public ResponseEntity<Problem> create(@Valid @RequestBody Problem problem, Authentication auth) {
        Problem created = problemService.create(problem, auth.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Problem> update(@PathVariable String id, @Valid @RequestBody Problem problem) {
        return ResponseEntity.ok(problemService.update(id, problem));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        problemService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
