package com.mailService.mailSender.service;

import com.mailService.mailSender.dto.JobApplicationSubmittedMessage;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@Service
public class SendEmailService {

    @Autowired
    private JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    private String senderEmail;




    public void sendMail(String recipient, String subject, String content) {
        String template;
        try {
            // Load HTML template
            template = new String(Files.readAllBytes(Paths.get("/Users/yadavrohit/Downloads/mailSender/src/main/resources/templates/email-Verification-template.html")));
        } catch (IOException e) {
            throw new RuntimeException("Error reading email template", e);
        }

        // Replace placeholders in the template
        template = template.replace("${recipient}", recipient);
        template = template.replace("${subject}", subject);
        template = template.replace("${verificationLink}", content);

        // Create a MIME message
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();

        try {
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
            helper.setFrom(senderEmail);
            helper.setTo(recipient);
            helper.setSubject(subject);
            helper.setText(template, true); // true indicates HTML content

            // Send email
            javaMailSender.send(mimeMessage);
        } catch (MessagingException e) {
            throw new RuntimeException("Error creating or sending email", e);
        }
    }

}
