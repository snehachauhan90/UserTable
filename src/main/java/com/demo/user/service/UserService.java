package com.demo.user.service;

import com.demo.user.dto.request.*;
import com.demo.user.dto.response.ApiResponse;

public interface UserService {

    ApiResponse<?> registerUser(RegisterUserRequest request);

    ApiResponse<?> loginUser(LoginRequest request);

    ApiResponse<?> sendEmailOtp(EmailOtpRequest request);

    ApiResponse<?> verifyEmailOtp(VerifyOtpRequest request);

    ApiResponse<?> resetPassword(ResetPasswordRequest request);

    ApiResponse<?> resetPasswordVerify(ResetPasswordVerifyRequest request);

    ApiResponse<?> updatePassword(Long userId, UpdatePasswordRequest request);
}
