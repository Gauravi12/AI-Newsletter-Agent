package com.Gauravi.ai_newsletter_agent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class AiNewsletterAgentApplication {

	public static void main(String[] args) {

		SpringApplication.run(AiNewsletterAgentApplication.class, args);

	}

}
