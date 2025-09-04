//package com.demo.user.service;
//
//import com.demo.user.dto.request.*;
//import com.demo.user.dto.response.ApiResponse;
//
//import jakarta.validation.Valid;
//
//public interface UserService {
//
//    ApiResponse<?> registerUser(RegisterUserRequest request);
//
//    ApiResponse<?> loginUser(LoginRequest request);
//    
//    ApiResponse<?> logoutUser(String token, Long userId);
//
//    ApiResponse<?> sendEmailOtp(@Valid EmailOtpRequest request);
//
//   ApiResponse<?> verifyEmailOtp(VerifyOtpRequest request);
//
//    ApiResponse<?> resetPassword(ResetPasswordRequest request);
//
//    ApiResponse<?> resetPasswordVerify(ResetPasswordVerifyRequest request);
//
//    ApiResponse<?> updatePassword(String token, UpdatePasswordRequest request);
//
//}

package com.demo.user.service;

import com.demo.user.dto.request.*;
import com.demo.user.dto.response.ApiResponse;
import com.demo.user.entity.User;

public interface UserService {
    ApiResponse<?> registerUser(RegisterUserRequest request);
    ApiResponse<?> sendEmailOtp(EmailOtpRequest request);
    ApiResponse<?> verifyEmailOtp(VerifyOtpRequest request);
//    ApiResponse<?> loginUser(LoginRequest request);
    ApiResponse<?> loginUser(User request);
    ApiResponse<?> logoutUser(String token, Long userId);
//    ApiResponse<?> editProfile(Long userId, EditProfileRequest request, String token);
	ApiResponse<?> editProfile(Long userId, User request, String token);
//    ApiResponse<?> resetPassword(ResetPasswordRequest request);
	ApiResponse<?> resetPassword(User request);
    ApiResponse<?> resetPasswordVerify(ResetPasswordVerifyRequest request);
    ApiResponse<?> updatePassword(String token, UpdatePasswordRequest request);

	
}

