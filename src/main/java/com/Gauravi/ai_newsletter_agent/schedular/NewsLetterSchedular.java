package com.Gauravi.ai_newsletter_agent.schedular;

import com.Gauravi.ai_newsletter_agent.service.EmailService;
import com.Gauravi.ai_newsletter_agent.service.NewsLetterService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class NewsLetterSchedular {
    private final EmailService emailService;
    private final NewsLetterService newsLetterService;
    public NewsLetterSchedular(EmailService emailService , NewsLetterService newsLetterService){
        this.emailService = emailService;
        this.newsLetterService = newsLetterService;
    }

    @Scheduled(cron = "0 0 7 * * *" , zone = "Asia/Kolkata")
    public void sendMorningNewsLetter(){
        System.out.println("7 AM — Generating newsletter...");
        String newsletter = newsLetterService.generateNewsLetter();
        emailService.sendNewsLetter(newsletter);
        System.out.println("Done! Newsletter sent.");
    }
}
