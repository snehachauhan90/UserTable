package com.demo.user.service;

import jakarta.mail.*;
import jakarta.mail.internet.*;

import java.util.Properties;

public class EmailService {

	private static boolean flag = false;
//    public static void main(String[] args) {
	public static boolean sendEmailOtp(String to, String otp) {

//		String otp = OTPGenerator.generateOtp();
		
        // Sender's email credentials
        final String username = "info@vittpath.com";
        final String password = "@1234Asdf@"; // Use App Password ideally

        // Recipient's email
//        String toEmail = "snehachauhan635@gmail.com";  // Replace with actual recipient
        String toEmail = to;
        
        // SMTP server configuration
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
//        props.put("mail.smtp.starttls.enable", "true"); // TLS
        props.put("mail.smtp.ssl.enable", "true");
//        props.put("mail.smtp.host", "smtp.vittpath.com"); // Replace with actual SMTP server
        props.put("mail.smtp.host", "smtp.hostinger.com");
        props.put("mail.smtp.port", "465"); // TLS port (or use 465 for SSL)

        // Create a session with authentication
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try {
            // Create the email message
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(toEmail)
            );
//            message.setSubject("Test Email from Java");
//            message.setText("Hello,\n\nThis is a test email sent from Java code!");
//            message.setText("I Send Java Mail Code on whatsApp check that!");
            message.setSubject("OTP");
//            message.setText("Your OTP : "+OTPGenerator.generateOtp());
            message.setText("Your OTP : "+otp);
            

            // Send the message
            Transport.send(message);
            flag = true;

            System.out.println("Email sent successfully!");

        } catch (MessagingException e) {
            e.printStackTrace();
            return flag;
        }
        System.out.println("finish");
        
        return flag;
    }
}