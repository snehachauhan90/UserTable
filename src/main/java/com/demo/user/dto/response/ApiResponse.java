package com.demo.user.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {
    private String status;   // SUCCESS / FAILURE
    private String code;     // HTTP status code (200, 400, 500...)
    private T data;          // Any response body (User, Otp, etc.)
    private String message;  // Custom message
}
