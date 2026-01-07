package com.example.projectmanagement.controller;

import com.example.projectmanagement.dto.ErrorDetailsDTO;
import com.example.projectmanagement.exceptions.ResourceNotFoundException;
import io.jsonwebtoken.JwtException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.nio.file.AccessDeniedException;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDetailsDTO> handleMissingResource(
            ResourceNotFoundException ex,
            WebRequest request) {

        ErrorDetailsDTO payload = new ErrorDetailsDTO(
                LocalDateTime.now(),
                ex.getMessage(),
                request.getDescription(false),
                HttpStatus.NOT_FOUND.value()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(payload);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        Map<String, String> validationErrors = new LinkedHashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String field = ((FieldError) error).getField();
            validationErrors.put(field, error.getDefaultMessage());
        });

        ErrorDetailsDTO payload = new ErrorDetailsDTO(
                LocalDateTime.now(),
                "Validation failed",
                validationErrors.toString(),
                HttpStatus.BAD_REQUEST.value()
        );

        return ResponseEntity.badRequest().body(payload);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorDetailsDTO> handleForbiddenAccess(
            AccessDeniedException ex,
            WebRequest request) {

        ErrorDetailsDTO payload = new ErrorDetailsDTO(
                LocalDateTime.now(),
                "Access denied: insufficient permissions.",
                request.getDescription(false),
                HttpStatus.FORBIDDEN.value()
        );

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(payload);
    }

    @ExceptionHandler({ AuthenticationException.class, JwtException.class })
    public ResponseEntity<ErrorDetailsDTO> handleAuthFailures(
            RuntimeException ex,
            WebRequest request) {

        ErrorDetailsDTO payload = new ErrorDetailsDTO(
                LocalDateTime.now(),
                "Authentication error: " + ex.getMessage(),
                request.getDescription(false),
                HttpStatus.UNAUTHORIZED.value()
        );

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(payload);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetailsDTO> handleUnhandledErrors(
            Exception ex,
            WebRequest request) {

        ErrorDetailsDTO payload = new ErrorDetailsDTO(
                LocalDateTime.now(),
                "Internal server error occurred.",
                request.getDescription(false),
                HttpStatus.INTERNAL_SERVER_ERROR.value()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(payload);
    }
}
