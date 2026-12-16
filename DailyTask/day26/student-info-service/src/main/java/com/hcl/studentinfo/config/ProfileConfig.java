package com.hcl.studentinfo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class ProfileConfig {

    @Bean
    @Profile("dev")
    public CommandLineRunner devMessage() {
        return args -> System.out.println(
                "Development environment activated"
        );
    }

    @Bean
    @Profile("prod")
    public CommandLineRunner prodMessage() {
        return args -> System.out.println(
                "Production environment activated"
        );
    }

    @Bean
    @Profile("test")
    public CommandLineRunner testMessage() {
        return args -> System.out.println(
                "Testing environment activated"
        );
    }
}