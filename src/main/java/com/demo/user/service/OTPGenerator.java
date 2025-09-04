package com.demo.user.service;

import java.security.SecureRandom;
import java.util.stream.Collectors;

public class OTPGenerator {
	
//	private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
	private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
	private static final SecureRandom random = new SecureRandom();
    private static final int OTP_LENGTH = 6;

    public static String generateOtp() {
//        int otp = 100000 + random.nextInt(900000); // always 6 digits
//        return String.valueOf(otp);
    	return random.ints(OTP_LENGTH, 0, CHARACTERS.length())
                .mapToObj(CHARACTERS::charAt)
                .map(Object::toString)
                .collect(Collectors.joining());
    }
    
//    public static void main(String[] args) {
//		System.out.println(generateOtp());
//	}
}
