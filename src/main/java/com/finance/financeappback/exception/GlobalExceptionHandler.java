package com.finance.financeappback.exception;

import com.finance.financeappback.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<ApiResponse<Object>> handleResourceNotFoundException(
                        ResourceNotFoundException ex, WebRequest request) {

                ApiResponse<Object> response = ApiResponse.notFound(ex.getMessage());
                return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        @ExceptionHandler(InsufficientBalanceException.class)
        public ResponseEntity<ApiResponse<Object>> handleInsufficientBalanceException(
                        InsufficientBalanceException ex, WebRequest request) {

                ApiResponse<Object> response = ApiResponse.error(
                                HttpStatus.BAD_REQUEST.value(),
                                "Insufficient Balance",
                                ex.getMessage(),
                                "INSUFFICIENT_BALANCE");
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<ApiResponse<Object>> handleValidationException(
                        MethodArgumentNotValidException ex, WebRequest request) {

                String message = ex.getBindingResult().getFieldErrors().stream()
                                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                                .collect(Collectors.joining(", "));

                ApiResponse<Object> response = ApiResponse.badRequest(message);
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

        @ExceptionHandler(IllegalArgumentException.class)
        public ResponseEntity<ApiResponse<Object>> handleIllegalArgumentException(
                        IllegalArgumentException ex, WebRequest request) {

                ApiResponse<Object> response = ApiResponse.badRequest(ex.getMessage());
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

        @ExceptionHandler(Exception.class)
        public ResponseEntity<ApiResponse<Object>> handleGlobalException(
                        Exception ex, WebRequest request) {

                ApiResponse<Object> response = ApiResponse.internalError(ex.getMessage());
                return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
}
