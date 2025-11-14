package com.algaworks.algacomments.moderate;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SpringBootApplication
public class ModerateApplication {

	static void main(String[] args) {
		SpringApplication.run(ModerateApplication.class, args);
	}

}
