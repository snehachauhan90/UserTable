package com.demo.user.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String phoneNo;

    private String password;

    private String dob;   // aap chahe to LocalDate bhi use kar sakte ho
    private String gender;

//    @Enumerated(EnumType.STRING)
    private UserStatus status; // verificationPending, Verified, Active, Disabled

    // 🔽 Extra fields for Edit Profile
    private String alternatePhone;

    private String profilePic;

    private String tradingExperience;

    private String highestEducation;

    private Double monthlyEarning;

    private String aadharCardNo;

    private String panCardNo;

    private String profession;

}
