package com.example.chicanalab15;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Chicanalab15Application {

	public static void main(String[] args) {
		SpringApplication.run(Chicanalab15Application.class, args);
	}
        
        @GetMapping("/")
    public String home() {
        return "Hola desde Spring Boot en Railway + GitHub Actions + Chicana";
    }


}
