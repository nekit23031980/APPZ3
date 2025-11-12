package com.example.lab;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        // Ця команда запустить Spring, який просканує всі ваші
        // класи (@RestController, @Service, @Repository) і зв'яже їх
        SpringApplication.run(Application.class, args);
    }
}