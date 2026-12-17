package com.hcl.auth.config;

import com.hcl.auth.entity.User;
import com.hcl.auth.repository.UserRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Component
@Profile("dev")
public class DemoDataInitializer implements CommandLineRunner {

    private static final Logger logger =
            LoggerFactory.getLogger(DemoDataInitializer.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${DEMO_PASSWORD}")
    private String demoPassword;

    public DemoDataInitializer(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {

        if (demoPassword.isBlank()
                || demoPassword.length() < 12
                || demoPassword.getBytes(
                StandardCharsets.UTF_8).length > 72) {

            throw new IllegalArgumentException(
                    "Demo password must have at least 12 characters "
                            + "and must not exceed 72 UTF-8 bytes");
        }

        List<String> demoEmails = new ArrayList<>(List.of(
                "officer@example.com",
                "tcs@example.com",
                "infosys@example.com",
                "hcl@example.com",
                "subiksha@example.com",
                "varshini@example.com",
                "kalaimathi@example.com",
                "ridhu@example.com",
                "adharsh@example.com",
                "meena@example.com",
                "priya@example.com",
                "arun@example.com",
                "divya@example.com",
                "karthik@example.com",
                "faculty@example.com"
));
// Include additional student demo accounts
for (int i = 11; i <= 100; i++) {
    demoEmails.add("student" + i + "@example.com");
}
        int updatedCount = 0;

        for (String email : demoEmails) {

            User user = userRepository.findByEmail(email)
                    .orElse(null);

            if (user != null
                    && !user.isActive()
                    && "SEED_LOGIN_DISABLED"
                    .equals(user.getPasswordHash())) {

                user.setPasswordHash(
                        passwordEncoder.encode(demoPassword));

                user.setActive(true);

                userRepository.save(user);

                updatedCount++;
            }
        }

        logger.info(
                "Demo accounts initialized: {}", updatedCount);
    }
}