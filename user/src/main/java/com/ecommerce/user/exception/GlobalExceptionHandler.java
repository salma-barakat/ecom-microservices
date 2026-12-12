package com.ecommerce.user.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException e) {
        log.info("Inside handleValidationErrors: getting msg {}", e.getMessage());
        Map<String, String> errors = new HashMap<>();
        // Field errors (form inputs)
        e.getBindingResult().getFieldErrors()
                .forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));

        // Global errors (cross-field logic)
        e.getBindingResult().getGlobalErrors()
                .forEach(err -> errors.put(err.getObjectName(), err.getDefaultMessage()));

        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(value = {UserNotFoundException.class})
    public ResponseEntity<ApiError> handleNotFoundException(Exception e) {
        log.info("Inside handleNotFoundException: getting msg {}", e.getMessage());
        return new ResponseEntity<>(new ApiError(404, e.getMessage()),
                HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(value = Exception.class)
    public ResponseEntity<ApiError> handleGeneralException(Exception e) {
        log.info("Inside handleGeneralException: getting msg {}", e.getMessage());
        return  new ResponseEntity<>(new ApiError(500, "Unexpected server error."),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

