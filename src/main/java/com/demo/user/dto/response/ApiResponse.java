package com.demo.user.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ApiResponse<T> {
    private String status;
    private String code;
    private Long userId;
    private String message;
    private T data;
    private String token;

    // ✅ common use-case constructor (without data & token)
    public ApiResponse(String status, String code, Long userId, String message) {
        this.status = status;
        this.code = code;
        this.userId = userId;
        this.message = message;
    }

    // ✅ another constructor if token is also required
    public ApiResponse(String status, String code, Long userId, String message, String token) {
        this.status = status;
        this.code = code;
        this.userId = userId;
        this.message = message;
        this.token = token;
    }

    // ✅ full constructor if data is required
    public ApiResponse(String status, String code, Long userId, String message, T data, String token) {
        this.status = status;
        this.code = code;
        this.userId = userId;
        this.message = message;
        this.data = data;
        this.token = token;
    }
}
