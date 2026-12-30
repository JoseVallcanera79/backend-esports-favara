package com.backend.esports.backend_esports;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class BackendEsportsApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendEsportsApplication.class, args);
	}

}
