package com.ojx.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "submissions")
public class Submission {

    @Id
    private String id;

    private String userId;
    private String problemId;
    private String language;
    private String sourceCode;
    private Status status = Status.PENDING;
    private long executionTimeMs;
    private int testCasesPassed;
    private int totalTestCases;
    private String compilerOutput;
    private String runtimeOutput;
    private Instant submittedAt = Instant.now();

    public enum Status {
        PENDING, RUNNING, ACCEPTED, WRONG_ANSWER,
        COMPILATION_ERROR, RUNTIME_ERROR,
        TIME_LIMIT_EXCEEDED, MEMORY_LIMIT_EXCEEDED
    }

    public Submission() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getProblemId() { return problemId; }
    public void setProblemId(String problemId) { this.problemId = problemId; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public String getSourceCode() { return sourceCode; }
    public void setSourceCode(String sourceCode) { this.sourceCode = sourceCode; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public long getExecutionTimeMs() { return executionTimeMs; }
    public void setExecutionTimeMs(long executionTimeMs) { this.executionTimeMs = executionTimeMs; }

    public int getTestCasesPassed() { return testCasesPassed; }
    public void setTestCasesPassed(int testCasesPassed) { this.testCasesPassed = testCasesPassed; }

    public int getTotalTestCases() { return totalTestCases; }
    public void setTotalTestCases(int totalTestCases) { this.totalTestCases = totalTestCases; }

    public String getCompilerOutput() { return compilerOutput; }
    public void setCompilerOutput(String compilerOutput) { this.compilerOutput = compilerOutput; }

    public String getRuntimeOutput() { return runtimeOutput; }
    public void setRuntimeOutput(String runtimeOutput) { this.runtimeOutput = runtimeOutput; }

    public Instant getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(Instant submittedAt) { this.submittedAt = submittedAt; }
}
