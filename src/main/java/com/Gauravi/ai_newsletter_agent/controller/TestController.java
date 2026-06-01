package com.Gauravi.ai_newsletter_agent.controller;

import com.Gauravi.ai_newsletter_agent.service.EmailService;
import com.Gauravi.ai_newsletter_agent.service.NewsLetterService;
import com.Gauravi.ai_newsletter_agent.tools.WebSearchTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    //only variables
    private final NewsLetterService newsLetterService;
    private final EmailService emailService;

    //sprint container give this objects
    public TestController(NewsLetterService newsLetterService , EmailService emailService){
        this.newsLetterService = newsLetterService;
        this.emailService = emailService;
    }

    @GetMapping(value = "/test" , produces = "text/html")
    public String newsLetter(){
        return newsLetterService.generateNewsLetter();
    }

    @GetMapping("/send-newsletter")
    public String sendMessage(){
        String newsLetter = newsLetterService.generateNewsLetter();
        emailService.sendNewsLetter(newsLetter);
        return "✅ Newsletter generated and sent to your inbox!";
    }

}
