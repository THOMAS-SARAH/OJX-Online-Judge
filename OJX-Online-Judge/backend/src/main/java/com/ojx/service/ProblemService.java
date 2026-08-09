package com.ojx.service;

import com.ojx.exception.ResourceNotFoundException;
import com.ojx.model.Problem;
import com.ojx.model.TestCase;
import com.ojx.repository.ProblemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProblemService {

    private final ProblemRepository problemRepository;

    public ProblemService(ProblemRepository problemRepository) {
        this.problemRepository = problemRepository;
    }

    public List<Problem> getAll(String difficulty, String tag, String search) {
        if (difficulty != null && !difficulty.isBlank()) {
            return problemRepository.findByDifficulty(Problem.Difficulty.valueOf(difficulty.toUpperCase()));
        }
        if (tag != null && !tag.isBlank()) {
            return problemRepository.findByTagsContaining(tag);
        }
        if (search != null && !search.isBlank()) {
            return problemRepository.findByTitleContainingIgnoreCase(search);
        }
        return problemRepository.findAll();
    }

    // Public view: strips hidden test cases
    public Problem getByIdPublic(String id) {
        Problem problem = getByIdInternal(id);
        Problem copy = new Problem();
        copy.setId(problem.getId());
        copy.setTitle(problem.getTitle());
        copy.setDescription(problem.getDescription());
        copy.setDifficulty(problem.getDifficulty());
        copy.setTags(problem.getTags());
        copy.setConstraints(problem.getConstraints());
        copy.setInputFormat(problem.getInputFormat());
        copy.setOutputFormat(problem.getOutputFormat());
        copy.setSupportedLanguages(problem.getSupportedLanguages());
        copy.setStarterCode(problem.getStarterCode());
        copy.setCreatedAt(problem.getCreatedAt());

        List<TestCase> publicOnly = problem.getTestCases().stream()
                .filter(tc -> !tc.isHidden())
                .collect(Collectors.toList());
        copy.setTestCases(publicOnly);

        return copy;
    }

    // Internal use only (execution/judge service) - includes hidden test cases
    public Problem getByIdInternal(String id) {
        return problemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Problem not found"));
    }

    public Problem create(Problem problem, String adminId) {
        problem.setCreatedBy(adminId);
        return problemRepository.save(problem);
    }

    public Problem update(String id, Problem updated) {
        Problem existing = getByIdInternal(id);
        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setDifficulty(updated.getDifficulty());
        existing.setTags(updated.getTags());
        existing.setConstraints(updated.getConstraints());
        existing.setInputFormat(updated.getInputFormat());
        existing.setOutputFormat(updated.getOutputFormat());
        existing.setTestCases(updated.getTestCases());
        existing.setSupportedLanguages(updated.getSupportedLanguages());
        existing.setStarterCode(updated.getStarterCode());
        return problemRepository.save(existing);
    }

    public void delete(String id) {
        if (!problemRepository.existsById(id)) {
            throw new ResourceNotFoundException("Problem not found");
        }
        problemRepository.deleteById(id);
    }
}
