package com.hcl.books.config;

import com.hcl.books.model.Role;
import com.hcl.books.model.User;
import com.hcl.books.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initializeUsers(
            UserRepository repository,
            PasswordEncoder encoder) {

        return args -> {

            if (!repository.existsByUsername("user")) {
                repository.save(new User(
                        "user",
                        encoder.encode("user123"),
                        Role.USER
                ));
            }

            if (!repository.existsByUsername("admin")) {
                repository.save(new User(
                        "admin",
                        encoder.encode("admin123"),
                        Role.ADMIN
                ));
            }
        };
    }
}