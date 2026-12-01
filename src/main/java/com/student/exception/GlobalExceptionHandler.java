package com.student.exception;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.validation.FieldError;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> validation(MethodArgumentNotValidException e) {

        Map<String, String> errors = new LinkedHashMap<>();

        for (FieldError f : e.getBindingResult().getFieldErrors())
            errors.put(f.getField(), f.getDefaultMessage());

        return ResponseEntity.badRequest()
                .body(Map.of("status", 400, "errors", errors));

    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> missing(IllegalArgumentException e) {

        return ResponseEntity.status(404)
                .body(Map.of("status", 404, "message", e.getMessage()));

    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, Object>> constraint(ConstraintViolationException e) {

        return ResponseEntity.badRequest()
                .body(Map.of("status", 400, "message", e.getMessage()));

    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> unreadable(HttpMessageNotReadableException e) {

        return ResponseEntity.badRequest()
                .body(Map.of("status", 400,
                        "message", "Invalid request data. Check marks and date format (YYYY-MM-DD)."));

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> other(Exception e) {

        return ResponseEntity.status(500)
                .body(Map.of("status", 500, "message", "Unexpected server error"));

    }

}