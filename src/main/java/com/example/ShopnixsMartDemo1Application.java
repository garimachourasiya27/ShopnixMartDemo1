package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@SpringBootApplication
public class ShopnixsMartDemo1Application {

	public static void main(String[] args) {
		SpringApplication.run(ShopnixsMartDemo1Application.class, args);
	}

}
