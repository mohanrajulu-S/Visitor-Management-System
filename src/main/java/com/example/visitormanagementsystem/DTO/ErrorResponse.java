package com.example.visitormanagementsystem.DTO;

import java.time.LocalDateTime;

public class ErrorResponse
{
    private String message;
    private int Status;
    private LocalDateTime timestamp;

    public ErrorResponse(String message, int status) {
        this.message = message;
        Status = status;
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public int getStatus() {
        return Status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
