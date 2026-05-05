package com.example.security;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class SecurityApplication {

	public static void main(String[] args) {
		SpringApplication.run(SecurityApplication.class, args);
	}

	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public CommandLineRunner debug(ApplicationContext context) {
		return args -> {
			String[] beans = context.getBeanNamesForType(UserDetailsService.class);
			System.out.println("UserDetailsService beans:");
			for (String b : beans) {
				System.out.println(b);
			}
		};
	}

	@Bean //how it will get the config object in
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config){
		return config.getAuthenticationManager();
	}
}
