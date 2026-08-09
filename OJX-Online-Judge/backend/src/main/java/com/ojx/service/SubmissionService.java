package com.ojx.service;

import com.ojx.dto.SubmissionRequest;
import com.ojx.exception.ResourceNotFoundException;
import com.ojx.model.Problem;
import com.ojx.model.Submission;
import com.ojx.model.User;
import com.ojx.repository.SubmissionRepository;
import com.ojx.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final UserRepository userRepository;
    private final ProblemService problemService;
    private final JudgeService judgeService;

    public SubmissionService(SubmissionRepository submissionRepository,
                              UserRepository userRepository,
                              ProblemService problemService,
                              JudgeService judgeService) {
        this.submissionRepository = submissionRepository;
        this.userRepository = userRepository;
        this.problemService = problemService;
        this.judgeService = judgeService;
    }

    public Submission submit(String userId, SubmissionRequest request) {
        Problem problem = problemService.getByIdInternal(request.getProblemId());

        Submission submission = new Submission();
        submission.setUserId(userId);
        submission.setProblemId(request.getProblemId());
        submission.setLanguage(request.getLanguage());
        submission.setSourceCode(request.getSourceCode());
        submission.setStatus(Submission.Status.RUNNING);
        submission = submissionRepository.save(submission);

        JudgeService.JudgeResult result = judgeService.evaluate(
                problem, request.getLanguage(), request.getSourceCode(), request.isRunOnly());

        submission.setStatus(result.status());
        submission.setTestCasesPassed(result.passed());
        submission.setTotalTestCases(result.total());
        submission.setCompilerOutput(result.compilerOutput());
        submission.setRuntimeOutput(result.runtimeOutput());
        submission.setExecutionTimeMs(result.executionTimeMs());
        submission = submissionRepository.save(submission);

        // Only update stats for real "Submit" runs (not sample "Run" checks)
        if (!request.isRunOnly()) {
            updateUserStats(userId, request.getProblemId(), result.status());
        }

        return submission;
    }

    public Submission getById(String id) {
        return submissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Submission not found"));
    }

    public List<Submission> getMySubmissions(String userId) {
        return submissionRepository.findByUserIdOrderBySubmittedAtDesc(userId);
    }

    private void updateUserStats(String userId, String problemId, Submission.Status status) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        user.setTotalSubmissions(user.getTotalSubmissions() + 1);

        if (status == Submission.Status.ACCEPTED) {
            user.setAcceptedSubmissions(user.getAcceptedSubmissions() + 1);
            user.getSolvedProblems().add(problemId);
        }

        userRepository.save(user);
    }
}
