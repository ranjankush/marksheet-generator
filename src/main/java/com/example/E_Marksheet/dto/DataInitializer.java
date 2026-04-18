package com.example.E_Marksheet.dto;

import com.example.E_Marksheet.model.Faculty;
import com.example.E_Marksheet.model.Role;
import com.example.E_Marksheet.repository.FacultyRepository;
import com.example.E_Marksheet.repository.RoleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    private static final Logger logger =
            LoggerFactory.getLogger(DataInitializer.class);

    @Bean
    CommandLineRunner initAdmin(
            RoleRepository roleRepository,
            FacultyRepository facultyRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            Role adminRole = roleRepository.findByName("ADMIN")
                    .orElseGet(() -> roleRepository.save(new Role("ADMIN")));

            logger.info("ADMIN role ensured");

            String adminEmail = "admin@mmu.edu";
            String adminEmployeeId = "ADMIN001";

            boolean exists =
                    facultyRepository.findByEmail(adminEmail).isPresent()
                            || facultyRepository.findByEmployeeId(adminEmployeeId).isPresent();

            if (!exists) {
                Faculty admin = new Faculty();
                admin.setEmployeeId(adminEmployeeId);
                admin.setName("System Administrator");
                admin.setEmail(adminEmail);
                admin.setPassword(passwordEncoder.encode(adminEmployeeId));
                admin.setRole(adminRole);
                admin.setAdmin(true);
                admin.setEnabled(true);

                facultyRepository.save(admin);

                logger.info("Default ADMIN created: {}", adminEmail);
            } else {
                logger.info("Admin already exists");
            }
        };
    }
}
