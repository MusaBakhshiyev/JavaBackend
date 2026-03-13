package com.example.backendlearning;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class BackendLearningApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendLearningApplication.class, args);
    }

}
