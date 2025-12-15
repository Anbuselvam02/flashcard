package com.enoch.flashcard;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableFeignClients
public class FlashcardApplication {
	public static void main(String[] args) {
		SpringApplication.run(FlashcardApplication.class, args);
	}
}