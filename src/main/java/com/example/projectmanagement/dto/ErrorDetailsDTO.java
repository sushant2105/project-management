package com.example.projectmanagement.dto;

import java.time.LocalDateTime;

public class ErrorDetailsDTO {

    private LocalDateTime occurredAt;
    private String errorMessage;
    private String requestPath;
    private int httpStatus;

    public ErrorDetailsDTO(LocalDateTime occurredAt,
                           String errorMessage,
                           String requestPath,
                           int httpStatus) {
        this.occurredAt = occurredAt;
        this.errorMessage = errorMessage;
        this.requestPath = requestPath;
        this.httpStatus = httpStatus;
    }

    public LocalDateTime getTimestamp() {
        return occurredAt;
    }

    public void setTimestamp(LocalDateTime occurredAt) {
        this.occurredAt = occurredAt;
    }

    public String getMessage() {
        return errorMessage;
    }

    public void setMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getDetails() {
        return requestPath;
    }

    public void setDetails(String requestPath) {
        this.requestPath = requestPath;
    }

    public int getStatus() {
        return httpStatus;
    }

    public void setStatus(int httpStatus) {
        this.httpStatus = httpStatus;
    }

    @Override
    public String toString() {
        return "ErrorDetailsDTO{" +
                "timestamp=" + occurredAt +
                ", message='" + errorMessage + '\'' +
                ", details='" + requestPath + '\'' +
                ", status=" + httpStatus +
                '}';
    }
}
