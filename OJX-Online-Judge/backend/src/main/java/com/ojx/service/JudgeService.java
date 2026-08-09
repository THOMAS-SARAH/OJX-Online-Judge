package com.ojx.service;

import com.ojx.model.Problem;
import com.ojx.model.Submission;
import com.ojx.model.TestCase;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * PLACEHOLDER judge implementation.
 *
 * This does NOT execute user code and is NOT safe for real/untrusted submissions.
 * It exists so the submission flow (controller -> service -> verdict -> stats)
 * works end-to-end for demo purposes.
 *
 * Replace this with a real execution service that:
 *   - spins up an isolated Docker container per submission
 *   - compiles/runs the code against each TestCase
 *   - enforces CPU/memory/time limits
 *   - captures stdout/stderr and compares against expectedOutput
 *
 * See "Phase 7 - Code Execution" in the project plan for the target architecture:
 * Backend -> Submission Service -> Execution Service -> Docker Sandbox.
 */
@Service
public class JudgeService {

    public JudgeResult evaluate(Problem problem, String language, String sourceCode, boolean runOnly) {
        List<TestCase> testCases = problem.getTestCases().stream()
                .filter(tc -> !runOnly || !tc.isHidden())
                .toList();

        if (sourceCode == null || sourceCode.isBlank()) {
            return new JudgeResult(Submission.Status.COMPILATION_ERROR, 0, testCases.size(),
                    "Error: source code is empty", null, 0);
        }

        // --- MOCK EVALUATION ---
        // Naive heuristic so the demo has believable verdicts: we don't actually run
        // the code, we just check it isn't trivially empty/too short.
        int passed = sourceCode.trim().length() > 20 ? testCases.size() : 0;
        Submission.Status status = (passed == testCases.size() && !testCases.isEmpty())
                ? Submission.Status.ACCEPTED
                : Submission.Status.WRONG_ANSWER;

        long fakeExecTimeMs = 50 + (long) (Math.random() * 150);

        return new JudgeResult(status, passed, testCases.size(), null,
                "Mock execution - replace JudgeService with real Docker-based execution",
                fakeExecTimeMs);
    }

    public record JudgeResult(
            Submission.Status status,
            int passed,
            int total,
            String compilerOutput,
            String runtimeOutput,
            long executionTimeMs
    ) {}
}
