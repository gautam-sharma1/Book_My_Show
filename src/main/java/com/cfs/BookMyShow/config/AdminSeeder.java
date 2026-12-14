package com.cfs.BookMyShow.config;

import com.cfs.BookMyShow.entity.User;
import com.cfs.BookMyShow.enums.Role;
import com.cfs.BookMyShow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;


@Configuration
public class AdminSeeder {

  
    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.password}")
    private String adminPassword;

    @Value("${app.admin.name}")
    private String adminName;

    @Bean
    public CommandLineRunner seedAdmin(UserRepository userRepository,
                                       PasswordEncoder passwordEncoder){
        return args -> {

            
            if (userRepository.existsByEmail(adminEmail)) {
                return;   
            }

            User admin = User.builder()
                    .name(adminName)
                    .email(adminEmail)
                    
                    .password(passwordEncoder.encode(adminPassword))
                    .role(Role.ADMIN)     
                    .build();

            userRepository.save(admin);

            
            System.out.println(">>> First ADMIN created: " + adminEmail);
        };
    }
}
