package com.project.LogReg;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;

@SpringBootApplication(exclude = {UserDetailsServiceAutoConfiguration.class})
public class LogRegApplication {

	public static void main(String[] args) {
		SpringApplication.run(LogRegApplication.class, args);
	}

}
