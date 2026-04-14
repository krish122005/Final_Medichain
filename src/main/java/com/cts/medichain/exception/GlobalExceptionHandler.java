package com.cts.medichain.exception;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@ControllerAdvice
public class GlobalExceptionHandler {

    // 1. Handles Resource Not Found (ID not in DB or missing files thrown as RuntimeException)
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Object> handleNotFound(RuntimeException ex) {
        return buildResponse(HttpStatus.NOT_FOUND, "Resource Not Found", ex.getMessage());
    }

    // 2. Handles Validation and Business Logic Errors
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Object> handleValidation(IllegalArgumentException ex) {
        return buildResponse(HttpStatus.BAD_REQUEST, "Validation Error", ex.getMessage());
    }

    // 3. Handles Postman Date/Time Format Errors (Specific for Export API)
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Object> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String message = String.format("Parameter '%s' should be of type '%s'. Ensure dates follow ISO format (yyyy-MM-ddTHH:mm:ss).", 
                                        ex.getName(), ex.getRequiredType().getSimpleName());
        return buildResponse(HttpStatus.BAD_REQUEST, "Type Mismatch Error", message);
    }

    // 4. Handles Physical File Failures (Missing ZIPs or PDFs)
    @ExceptionHandler(IOException.class)
    public ResponseEntity<Object> handleFileError(IOException ex) {
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Storage Error",
            "The requested audit file is missing or inaccessible on the server storage path.");
    }

    // 5. Handles Spring Boot @Valid failures
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        return buildResponse(HttpStatus.BAD_REQUEST, "Argument Validation Failed", 
            ex.getBindingResult().getFieldError().getDefaultMessage());
    }

    // 6. Final Catch-all for unexpected crashes
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGlobalError(Exception ex) {
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error",
            "An unexpected system failure occurred: " + ex.getMessage());
    }

    // Helper Method to maintain consistent JSON structure
    private ResponseEntity<Object> buildResponse(HttpStatus status, String error, String message) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", status.value());
        body.put("error", error);
        body.put("message", message);
        return new ResponseEntity<>(body, status);
    }
}