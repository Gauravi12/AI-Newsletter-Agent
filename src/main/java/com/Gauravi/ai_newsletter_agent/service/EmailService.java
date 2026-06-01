package com.Gauravi.ai_newsletter_agent.service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMailMessage;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromMail;

    @Value("${newsletter.recipient}")
    private String toMail;

    public EmailService(JavaMailSender mailSender){
        this.mailSender = mailSender;
    }

    public void sendNewsLetter(String htmlContent){
        try{
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message , true , "UTF-8");
            helper.setFrom(fromMail);
            helper.setTo(toMail);
            helper.setSubject("🤖 Your AI Daily Digest is here!");
            helper.setText(htmlContent , true);
            mailSender.send(message);
            System.out.println("✅ Newsletter sent successfully to " + toMail);

        }catch (Exception e){
            System.out.println("❌ Failed to send email: " + e.getMessage());
        }
    }

}

