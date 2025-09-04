//package com.demo.user.service.impl;
//
//import com.demo.user.dto.request.*;
//import com.demo.user.dto.response.ApiResponse;
//import com.demo.user.entity.User;
//import com.demo.user.entity.UserStatus;
//import com.demo.user.repository.UserRepository;
//import com.demo.user.service.EmailService;
//import com.demo.user.service.UserService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class UserServiceImpl implements UserService {
//
//    private final UserRepository userRepository;
//    private final PasswordEncoder passwordEncoder; // ✅ ab yaha PasswordEncoder use karo
//
//    @Override
//    public ApiResponse<?> registerUser(RegisterUserRequest request) {
//        if (userRepository.existsByEmail(request.getEmail())) {
//            return new ApiResponse<>("FAILURE", "400", null, "User already exists");
//        }
//
//        User user = User.builder()
//                .username(request.getUsername())
//                .email(request.getEmail())
//                .phoneNo(request.getPhoneNo())
//                .password(passwordEncoder.encode(request.getPassword())) // ✅ yaha bhi same
//                .status(UserStatus.verificationPending)
//                .build();
//
//        userRepository.save(user);
//        return new ApiResponse<>("SUCCESS", "200", user.getId(), "User registered successfully");
//    }
//
//    @Override
//    public ApiResponse<?> loginUser(LoginRequest request) {
//        return new ApiResponse<>("SUCCESS", "200", null, "Login successful");
//    }
//
//    @Override
//    public ApiResponse<?> sendEmailOtp(EmailOtpRequest request) {
//    	try {
//    		boolean flag = EmailService.sendEmailOtp(request.getEmail());
//    		return new ApiResponse<>("SUCCESS", "200", null, "OTP sent");
//		} catch (Exception e) {
//	        return new ApiResponse<>("Failed!", "400", null, "OTP Not sent");
//		}
//    }
//
//    @Override
//    public ApiResponse<?> verifyEmailOtp(VerifyOtpRequest request) {
//        return new ApiResponse<>("SUCCESS", "200", null, "OTP verified");
//    }
//
//    @Override
//    public ApiResponse<?> resetPassword(ResetPasswordRequest request) {
//        return new ApiResponse<>("SUCCESS", "200", null, "Reset initiated");
//    }
//
//    @Override
//    public ApiResponse<?> resetPasswordVerify(ResetPasswordVerifyRequest request) {
//        return new ApiResponse<>("SUCCESS", "200", null, "Password reset verified");
//    }
//
//    @Override
//    public ApiResponse<?> updatePassword(Long userId, UpdatePasswordRequest request) {
//        return new ApiResponse<>("SUCCESS", "200", userId, "Password updated successfully");
//    }
//}
package com.demo.user.service.impl;

import com.demo.user.dto.request.*;
import com.demo.user.dto.response.ApiResponse;
import com.demo.user.entity.EmailOtp;
import com.demo.user.entity.User;
import com.demo.user.entity.UserStatus;
import com.demo.user.repository.EmailOtpRepository;
//import com.demo.user.entity.Otp;
import com.demo.user.repository.UserRepository;
import com.demo.user.service.EmailService;
import com.demo.user.service.OTPGenerator;
//import com.demo.user.repository.OtpRepository;
import com.demo.user.service.UserService;
//import com.demo.user.util.OtpUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
//    private final OtpRepository otpRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Autowired
//    private EmailOtpRequest emailOtpRequest;
    private EmailOtpRepository emailOtpRepository;

    // ==============================
    // Register User
    // ==============================
    @Override
    public ApiResponse<?> registerUser(RegisterUserRequest request) {
        if (userRepository.existsByEmail(request.getEmail()) || userRepository.existsByPhoneNo(request.getPhoneNo())) {
            return new ApiResponse<>("FAILURE", "400", null,
                    "User is Already registered with this Email or Phone. Please login", null, null);
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPhoneNo(request.getPhoneNo());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setDob(request.getDob());
        user.setGender(request.getGender());
//        user.setStatus("verificationPending");
        user.setStatus(UserStatus.VERIFICATION_PENDING);
        userRepository.save(user);

        return new ApiResponse<>("SUCCESS", "200", user.getId(), "User registered successfully", null, null);
    }

    // ==============================
    // Send Email OTP
    // ==============================
    @Override
    public ApiResponse<?> sendEmailOtp(EmailOtpRequest request) {
        Optional<User> userOpt = userRepository.findById(request.getUserId());
        if (userOpt.isEmpty() || !userOpt.get().getEmail().equals(request.getEmail())) {
            return new ApiResponse<>("FAILURE", "400", null, "Invalid User or Email mismatch", null, null);
        }

        User user = userOpt.get();

//        if ("AccountVerification".equalsIgnoreCase(request.getPurpose()) && 
//            !"VERIFICATION_PENDING".equalsIgnoreCase(user.getStatus())) {
//            return new ApiResponse<>("FAILURE", "400", user.getId(),
//                    "User is already " + user.getStatus(), null, null);
//        }
        if ("AccountVerification".equalsIgnoreCase(request.getPurpose()) &&
            user.getStatus() != UserStatus.VERIFICATION_PENDING) {
            return new ApiResponse<>("FAILURE", "400", user.getId(),
                    "User is already " + user.getStatus(), null, null);
        }


//        String otpCode = OtpUtil.generateOtp();
        String otpCode = OTPGenerator.generateOtp();
        EmailService.sendEmailOtp(user.getEmail(), otpCode);
        
//        EmailOtp otp = new EmailOtp(
//        		request.getUserId(),
//        		null,
//        		request.getEmail(),
//        		otpCode,
//                request.getPurpose(),
//                LocalDateTime.now().plusMinutes(15),
//                null);
        
//        EmailOtp otp = new EmailOtp(
//        		request.getUserId(),
//        		request.getEmail(),
//        		otpCode,
//                request.getPurpose(),
//                LocalDateTime.now().plusMinutes(15),
//                LocalDateTime.now()
//                );
        
//        EmailOtp otp = EmailOtp.builder()
//                .userId(request.getUserId())
//                .email(request.getEmail())
//                .otp(otpCode)
//                .purpose(request.getPurpose())
//                .expiryTime(LocalDateTime.now().plusMinutes(15))
//                .createdAt(LocalDateTime.now())
//                .build();
        
        EmailOtp otp = EmailOtp.builder()
                .user(user) // yaha foreign key set ho jayega
                .email(request.getEmail())
                .otp(otpCode)
                .purpose(request.getPurpose())
                .expiryTime(LocalDateTime.now().plusMinutes(15))
                .createdAt(LocalDateTime.now())
                .build();


        
        emailOtpRepository.save(otp);

        // TODO: integrate email service here
        return new ApiResponse<>("SUCCESS", "200", user.getId(), "OTP sent successfully", null, null);
    }

    // ==============================
    // Verify Email OTP
    // ==============================
    @Override
    public ApiResponse<?> verifyEmailOtp(VerifyOtpRequest request) {
        Optional<EmailOtp> otpOpt = emailOtpRepository.findByUserIdAndEmailAndOtpAndPurposeAndExpiryTimeAfter(
                request.getUserId(), request.getEmail(), request.getPurpose(), request.getOtp(), LocalDateTime.now());

        if (otpOpt.isEmpty()) {
            return new ApiResponse<>("FAILURE", "400", request.getUserId(), "Invalid or Expired OTP", null, null);
        }

        // If account verification then activate user
        if ("AccountVerification".equalsIgnoreCase(request.getPurpose())) {
            User user = userRepository.findById(request.getUserId()).orElseThrow();
            user.setStatus(UserStatus.ACTIVE);
            userRepository.save(user);
        }

        return new ApiResponse<>("SUCCESS", "200", request.getUserId(), "OTP Verification Successful", null, null);
    }

    // ==============================
    // Login User
    // ==============================
//    @Override
//    public ApiResponse<?> loginUser(LoginRequest request) {
//    public ApiResponse<?> loginUser(User request) {
//        Optional<User> userOpt = userRepository.findById(request.getId());
//        if (userOpt.isEmpty()) {
//            return new ApiResponse<>("FAILURE", "400", request.getId(), "Invalid UserId", null, null);
//        }
//
////        User user = userOpt.get();
////        if (!"Active"user.getStatus()) && !"Disabled".equalsIgnoreCase(user.getStatus())) {
////            return new ApiResponse<>("FAILURE", "400", user.getId(),
////                    "Login not allowed as account is not verified", null, null);
////        }
//
//        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
//            return new ApiResponse<>("FAILURE", "400", user.getId(), "Invalid Login Details", null, null);
//        }
//
//        String token = UUID.randomUUID().toString(); // TODO: replace with JWT
//        return new ApiResponse<>("SUCCESS", "200", user.getId(), "Logged In Successfully", null, token);
//    }
    
    // ==============================
    // Login User
    // ==============================
    @Override
    public ApiResponse<?> loginUser(User request) {
        // 1. Check if user exists
//        Optional<User> userOtp = userRepository.findById(request.getId());
    	Optional<User> userOtp = userRepository.findByEmailAndPassword(request.getEmail(), request.getPassword());
        if (userOtp.isEmpty()) {
            return new ApiResponse<>(
                    "FAILURE",
                    "400",
                    request.getId(),
                    "Invalid UserId",
                    null,
                    null
            );
        }

        User user = userOtp.get();

        // 2. Check user status
        if (user.getStatus() != UserStatus.ACTIVE && user.getStatus() != UserStatus.DISABLED) {
            return new ApiResponse<>(
                    "FAILURE",
                    "400",
                    user.getId(),
                    "Login not allowed as account is not verified. Current status: " + user.getStatus(),
                    null,
                    null
            );
        }

        // 3. Validate password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return new ApiResponse<>(
                    "FAILURE",
                    "400",
                    user.getId(),
                    "Invalid Login Details",
                    null,
                    null
            );
        }

        // 4. Generate JWT token (placeholder for now)
        String token = UUID.randomUUID().toString(); // 🔑 Replace later with real JWT

        // 5. Return success response
        return new ApiResponse<>(
                "SUCCESS",
                "200",
                user.getId(),
                "Logged In Successfully",
                null,
                token
        );
    }

    
    
    // ==============================
    // Logout User
    // ==============================
    @Override
    public ApiResponse<?> logoutUser(String token, Long userId) {
        // TODO: invalidate token in DB / cache
        return new ApiResponse<>("SUCCESS", "200", userId, "Logged Out Successfully", null, null);
    }

    // ==============================
    // Edit Profile
    // ==============================
    @Override
//    public ApiResponse<?> editProfile(Long userId, EditProfileRequest request, String token) {
    public ApiResponse<?> editProfile(Long userId, User request, String token) {
        User user = userRepository.findById(userId).orElseThrow();
        user.setUsername(request.getUsername());
        user.setDob(request.getDob());
        user.setPhoneNo(request.getPhoneNo());
        user.setAlternatePhone(request.getAlternatePhone());
        user.setProfilePic(request.getProfilePic());
        user.setTradingExperience(request.getTradingExperience());
        user.setHighestEducation(request.getHighestEducation());
        user.setMonthlyEarning(request.getMonthlyEarning());
        user.setAadharCardNo(request.getAadharCardNo());
        user.setPanCardNo(request.getPanCardNo());
        user.setProfession(request.getProfession());
        user.setGender(request.getGender());

        userRepository.save(user);
        return new ApiResponse<>("SUCCESS", "200", user.getId(), "Profile Updated Successfully", null, null);
    }

	@Override
	public ApiResponse<?> resetPasswordVerify(ResetPasswordVerifyRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ApiResponse<?> updatePassword(String token, UpdatePasswordRequest request) {
		// TODO Auto-generated method stub
		return null;
	}


    // ==============================
    // Reset Password (send otp)
    // ==============================
//    @Override
//    public ApiResponse<?> resetPassword(ResetPasswordRequest request) {   
//        Optional<User> userOpt = userRepository.findByIdAndEmail(request.getId(), request.getEmail());
//        if (userOpt.isEmpty()) {
//            return new ApiResponse<>("FAILURE", "400", request.getId(),
//                    "No user associated with this email", null, null);
//        }
//        // internally call sendEmailOtp
//        return sendEmailOtp(new EmailOtpRequest(request.getEmail(), request.getId(), "PasswordReset"));
//    }
	@Override
    public ApiResponse<?> resetPassword(User request) {   
        Optional<User> userOpt = userRepository.findByIdAndEmail(request.getId(), request.getEmail());
        if (userOpt.isEmpty()) {
            return new ApiResponse<>("FAILURE", "400", request.getId(),
                    "No user associated with this email", null, null);
        }
        // internally call sendEmailOtp
        return sendEmailOtp(new EmailOtpRequest(request.getEmail(), request.getId(), "PasswordReset"));
    }
//
//	@Override
//	public ApiResponse<?> resetPasswordVerify(ResetPasswordVerifyRequest request) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//	@Override
//	public ApiResponse<?> updatePassword(String token, UpdatePasswordRequest request) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//} 

    // ==============================
    // Reset Password Verify
    // ==============================
//    @Override
//    public ApiResponse<?> resetPasswordVerify(ResetPasswordVerifyRequest request) {
//        ApiResponse<?> otpResponse = verifyEmailOtp(new VerifyOtpRequest(
//                request.getUserId(), request.getEmail(), request.getOtp(), "PasswordReset"));
//
//        if ("FAILURE".equals(otpResponse.getStatus())) {
//            return otpResponse;
//        }
//
//        User user = userRepository.findById(request.getUserId()).orElseThrow();
//        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
//        userRepository.save(user);
//
//        return new ApiResponse<>("SUCCESS", "200", user.getId(),
//                "Otp verified and Password updated", null, null);
//    }
//   }
//
//    
//
//    // ==============================
//    // Update Password (change while logged in)
//    // ==============================
//    @Override
//    public ApiResponse<?> updatePassword(Long userId, UpdatePasswordRequest request) {
//        User user = userRepository.findById(userId).orElseThrow();
//        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
//            return new ApiResponse<>("FAILURE", "500", user.getId(), "CurrentPassword is wrong", null, null);
//        }
//
//        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
//        userRepository.save(user);
//        return new ApiResponse<>("SUCCESS", "200", user.getId(), "Password Updated Successfully", null, null);
//    }
//
//	@Override
//	public ApiResponse<?> updatePassword(String token, UpdatePasswordRequest request) {
//		// TODO Auto-generated method stub
//		return null;
//	}
} 
	
   

