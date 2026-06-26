//package com.yaksh.Service;
//
//
//import jakarta.mail.MessagingException;
//import jakarta.mail.internet.MimeMessage;
//import lombok.RequiredArgsConstructor;
//import org.springframework.mail.MailException;
//import org.springframework.mail.MailSendException;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.mail.javamail.MimeMessageHelper;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class EmailService {
//
//    private final JavaMailSender javaMailSender;
//
//    public void sendVerificationOtpEmail(String userEmail,String otp,String subject,String text) throws MessagingException {
//        try {
//            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
//            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(
//                    mimeMessage, "uft-8"
//            );
//
//            mimeMessageHelper.setSubject(subject);
//            mimeMessageHelper.setText(text);
//            mimeMessageHelper.setTo(userEmail);
//            javaMailSender.send(mimeMessage);
//        }
//        catch (MailException e){
//            System.out.println("error ---"+e);
//            throw new MailSendException("Failed to send email");
//        }
////        catch (MessagingException e){
////            throw new RuntimeException(e);
////        }
//    }
//}


package com.yaksh.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender javaMailSender;

    public void sendVerificationOtpEmail(String userEmail, String otp, String subject, String text, String frontend_url) throws MessagingException {
        try {
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            // FIXED: "uft-8" ko "utf-8" kiya
            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, "utf-8");

            mimeMessageHelper.setSubject(subject);

            // FIXED: OTP ko text ke saath joda taaki user ko OTP dikhe
            mimeMessageHelper.setText(text + " " + otp);

            mimeMessageHelper.setTo(userEmail);

            // Optional: Aap yahan setFrom bhi kar sakte hain agar properties me nahi kiya
            // mimeMessageHelper.setFrom("your-email@gmail.com");

            javaMailSender.send(mimeMessage);

            System.out.println("Email sent successfully to: " + userEmail);

        } catch (MailException e) {
            // Asali error print karein taaki debug ho sake (Password/Network issue)
            System.err.println("Mail Exception: " + e.getMessage());
            throw new RuntimeException("Email service down: " + e.getMessage());
        }
    }
}
