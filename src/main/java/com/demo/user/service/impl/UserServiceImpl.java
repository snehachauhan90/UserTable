package com.demo.user.service.impl;

import com.demo.user.dto.request.*;
import com.demo.user.dto.response.ApiResponse;
import com.demo.user.entity.User;
import com.demo.user.entity.UserStatus;
import com.demo.user.repository.UserRepository;
import com.demo.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // ✅ ab yaha PasswordEncoder use karo

    @Override
    public ApiResponse<?> registerUser(RegisterUserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            return new ApiResponse<>("FAILURE", "400", null, "User already exists");
        }

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .phoneNo(request.getPhoneNo())
                .password(passwordEncoder.encode(request.getPassword())) // ✅ yaha bhi same
                .status(UserStatus.VERIFICATION_PENDING)
                .build();

        userRepository.save(user);
        return new ApiResponse<>("SUCCESS", "200", user.getId(), "User registered successfully");
    }

    @Override
    public ApiResponse<?> loginUser(LoginRequest request) {
        return new ApiResponse<>("SUCCESS", "200", null, "Login successful");
    }

    @Override
    public ApiResponse<?> sendEmailOtp(EmailOtpRequest request) {
        return new ApiResponse<>("SUCCESS", "200", null, "OTP sent");
    }

    @Override
    public ApiResponse<?> verifyEmailOtp(VerifyOtpRequest request) {
        return new ApiResponse<>("SUCCESS", "200", null, "OTP verified");
    }

    @Override
    public ApiResponse<?> resetPassword(ResetPasswordRequest request) {
        return new ApiResponse<>("SUCCESS", "200", null, "Reset initiated");
    }

    @Override
    public ApiResponse<?> resetPasswordVerify(ResetPasswordVerifyRequest request) {
        return new ApiResponse<>("SUCCESS", "200", null, "Password reset verified");
    }

    @Override
    public ApiResponse<?> updatePassword(Long userId, UpdatePasswordRequest request) {
        return new ApiResponse<>("SUCCESS", "200", userId, "Password updated successfully");
    }
}
