package com.ojx.dto;

import jakarta.validation.constraints.NotBlank;

public class SubmissionRequest {
    @NotBlank
    private String problemId;

    @NotBlank
    private String language;

    @NotBlank
    private String sourceCode;

    private boolean runOnly = false; // true = Run (sample tests), false = Submit (all tests)

    public String getProblemId() { return problemId; }
    public void setProblemId(String problemId) { this.problemId = problemId; }
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    public String getSourceCode() { return sourceCode; }
    public void setSourceCode(String sourceCode) { this.sourceCode = sourceCode; }
    public boolean isRunOnly() { return runOnly; }
    public void setRunOnly(boolean runOnly) { this.runOnly = runOnly; }
}
