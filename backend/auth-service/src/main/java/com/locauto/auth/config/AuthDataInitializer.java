package com.locauto.auth.config;

import com.locauto.auth.entity.UserEntity;
import com.locauto.auth.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AuthDataInitializer {

    @Bean
    CommandLineRunner seedUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() > 0) {
                return;
            }

            userRepository.save(new UserEntity(null, "lea@locauto.fr", "Lea Martin", "Paris", "Premium",
                    "https://images.unsplash.com/photo-1494790108377-be9c29b29330?auto=format&fit=crop&w=400&q=80",
                    passwordEncoder.encode("demo123")));

            userRepository.save(new UserEntity(null, "nassim@locauto.fr", "Nassim Bensalem", "Lyon", "Business",
                    "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?auto=format&fit=crop&w=400&q=80",
                    passwordEncoder.encode("demo123")));
        };
    }
}
