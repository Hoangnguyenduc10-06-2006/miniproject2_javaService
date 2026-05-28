package com.example.library.exception;

import com.example.library.model.dto.response.ApiDataResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiDataResponse<Void>> handleValidation(
            MethodArgumentNotValidException ex) {

        ex.getBindingResult().getFieldErrors().forEach(fe ->
                log.warn("[VALIDATION_FAIL] field='{}', rejectedValue='{}', message='{}'",
                        fe.getField(), fe.getRejectedValue(), fe.getDefaultMessage())
        );

        String msg = ex.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("; "));

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        false,
                        "Dữ liệu không hợp lệ: " + msg,
                        null,
                        HttpStatus.BAD_REQUEST
                ),
                HttpStatus.BAD_REQUEST
        );
    }


    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ApiDataResponse<Void>> handleBookNotFound(
            BookNotFoundException ex) {

        log.error("[NOT_FOUND] {}", ex.getMessage());

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        false,
                        ex.getMessage(),
                        null,
                        HttpStatus.NOT_FOUND
                ),
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiDataResponse<Void>> handleGeneric(Exception ex) {
        log.error("[INTERNAL_ERROR] {}", ex.getMessage(), ex);

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        false,
                        "Lỗi hệ thống nội bộ",
                        null,
                        HttpStatus.INTERNAL_SERVER_ERROR
                ),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}
