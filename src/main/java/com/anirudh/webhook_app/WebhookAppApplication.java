package com.anirudh.webhook_app;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WebhookAppApplication implements CommandLineRunner {

	private final WebhookService webhookService;

	// Spring will inject this service automatically
	public WebhookAppApplication(WebhookService webhookService) {
		this.webhookService = webhookService;
	}

	public static void main(String[] args) {
		SpringApplication.run(WebhookAppApplication.class, args);
	}

	// This method runs automatically when app starts
	@Override
	public void run(String... args) throws Exception {
		webhookService.startProcess();
	}
}
