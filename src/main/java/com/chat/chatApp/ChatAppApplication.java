package com.chat.chatApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication(scanBasePackages = {"com.chat.chatApp", "config"})
public class ChatAppApplication {
	public static void main(String[] args) {
		SpringApplication.run(ChatAppApplication.class, args);
	}
}
