package com.finance.financeappback.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private Boolean error;
    private Integer code;
    private String title;
    private String message;
    private T data;
    private LocalDateTime date;
    private String type;

    // Métodos helper para crear respuestas exitosas
    public static <T> ApiResponse<T> success(T data, String message) {
        return ApiResponse.<T>builder()
                .error(false)
                .code(200)
                .title("Success")
                .message(message)
                .data(data)
                .date(LocalDateTime.now())
                .type("SUCCESS")
                .build();
    }

    public static <T> ApiResponse<T> created(T data, String message) {
        return ApiResponse.<T>builder()
                .error(false)
                .code(201)
                .title("Created")
                .message(message)
                .data(data)
                .date(LocalDateTime.now())
                .type("SUCCESS")
                .build();
    }

    // Métodos helper para crear respuestas de error
    public static <T> ApiResponse<T> error(Integer code, String title, String message, String type) {
        return ApiResponse.<T>builder()
                .error(true)
                .code(code)
                .title(title)
                .message(message)
                .data(null)
                .date(LocalDateTime.now())
                .type(type)
                .build();
    }

    public static <T> ApiResponse<T> badRequest(String message) {
        return error(400, "Bad Request", message, "VALIDATION_ERROR");
    }

    public static <T> ApiResponse<T> notFound(String message) {
        return error(404, "Not Found", message, "NOT_FOUND");
    }

    public static <T> ApiResponse<T> internalError(String message) {
        return error(500, "Internal Server Error", message, "INTERNAL_ERROR");
    }
}
