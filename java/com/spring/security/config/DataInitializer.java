package com.spring.security.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.spring.security.entity.UserEntity;
import com.spring.security.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.findByUsername("admin").isEmpty()) {
                UserEntity u = new UserEntity();
                u.setUsername("admin");
                u.setPassword(encoder.encode("admin123")); // encoded at startup
                u.setRoles("ADMIN"); // store without ROLE_ prefix
                repo.save(u);
                System.out.println("Created admin with password 'admin123'"); 
            }
        };
    }
}
