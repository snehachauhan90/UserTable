package com.demo.user.controller;

import com.demo.user.dto.request.*;
import com.demo.user.dto.response.ApiResponse;
import com.demo.user.entity.User;
import com.demo.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<?>> register(@Valid @RequestBody RegisterUserRequest request) {
        return ResponseEntity.ok(userService.registerUser(request));
    }

//    @PostMapping("/login")
//    public ResponseEntity<ApiResponse<?>> login(@Valid @RequestBody LoginRequest request) {
//        return ResponseEntity.ok(userService.loginUser(request));
//    }
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<?>> login(@Valid @RequestBody User request) {
        return ResponseEntity.ok(userService.loginUser(request));
    }
    
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<?>> logoutUser(
            @RequestHeader("token") String token,
            @RequestParam Long userId) {
        return ResponseEntity.ok(userService.logoutUser(token, userId));
    }


    @PostMapping("/send-otp")
    public ResponseEntity<ApiResponse<?>> sendOtp(@Valid @RequestBody EmailOtpRequest request) {
        return ResponseEntity.ok(userService.sendEmailOtp(request));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<ApiResponse<?>> verifyOtp(@Valid @RequestBody VerifyOtpRequest request) {
        return ResponseEntity.ok(userService.verifyEmailOtp(request));
    }

//    @PostMapping("/reset-password")
//    public ResponseEntity<ApiResponse<?>> resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
//        return ResponseEntity.ok(userService.resetPassword(request));
//    }
    @PostMapping("/reset-password")
    public ResponseEntity<ApiResponse<?>> resetPassword(@Valid @RequestBody User request) {
        return ResponseEntity.ok(userService.resetPassword(request));
    }

    @PostMapping("/reset-password-verify")
    public ResponseEntity<ApiResponse<?>> resetPasswordVerify(@Valid @RequestBody ResetPasswordVerifyRequest request) {
        return ResponseEntity.ok(userService.resetPasswordVerify(request));
    }

    @PostMapping("/update-password")
    public ResponseEntity<ApiResponse<?>> updatePassword(
            @RequestHeader("token") String token,
            @Valid @RequestBody UpdatePasswordRequest request) {
        return ResponseEntity.ok(userService.updatePassword(token, request));
    }

}
