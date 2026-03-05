package com.example.classwork23new;

import com.github.javafaker.Faker;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;
import tools.jackson.databind.ObjectMapper;

@SpringBootApplication
@EnableScheduling
public class Classwork23newApplication {

    public static void main(String[] args) {
        SpringApplication.run(Classwork23newApplication.class, args);
    }


    @Bean
    public ObjectMapper objectMapper(){
        return new ObjectMapper();

    } @Bean
    public Faker faker(){
        return new Faker();
    }
}
