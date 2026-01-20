package com.example.sinro.config;

import com.example.sinro.model.User;
import com.example.sinro.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(UserRepository userRepository) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                userRepository.save(new User("admin", "admin123"));
                System.out.println("Default user 'admin' created with password 'admin123'");
            }
        };
    }
}
