package com.demo.user.repository;

import com.demo.user.entity.EmailOtp;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;

public interface EmailOtpRepository extends JpaRepository<EmailOtp, Long> {

    // Find latest OTP for a given email and purpose
    Optional<EmailOtp> findTopByEmailAndPurposeOrderByCreatedAtDesc(String email, String purpose);

    // Find specific OTP record
    Optional<EmailOtp> findTopByEmailAndOtpAndPurposeOrderByCreatedAtDesc(
            String email, String otp, String purpose);

//	Optional<EmailOtp> findValidOtp(Long userId, String email, String purpose, String otp, LocalDateTime now);
    Optional<EmailOtp> findByUserIdAndEmailAndOtpAndPurposeAndExpiryTimeAfter(
            Long userId,
            String email,
            String otp,
            String purpose,
            LocalDateTime now
    );
}
