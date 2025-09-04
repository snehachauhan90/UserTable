package com.demo.user.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EditProfileRequest {
    private String username;
    private LocalDate dob;  // Better than String
    private String phoneNo;
    private String alternatePhone;
    private String profilePic;
    private String tradingExperience;
    private String highestEducation;
    private Double monthlyEarning;
    private String aadharCardNo;
    private String panCardNo;
    private String profession;
    private String gender; // Or Enum Gender if you prefer
}
