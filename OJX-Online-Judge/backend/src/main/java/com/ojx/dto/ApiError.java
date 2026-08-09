package com.ojx.dto;

import java.time.Instant;

public class ApiError {
    private boolean success = false;
    private String message;
    private Instant timestamp = Instant.now();
    private int status;

    public ApiError(String message, int status) {
        this.message = message;
        this.status = status;
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public Instant getTimestamp() { return timestamp; }
    public int getStatus() { return status; }
}
