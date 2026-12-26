package com.connectsphere.config;

import com.connectsphere.entity.Role;
import com.connectsphere.entity.User;
import com.connectsphere.enums.RoleType;
import com.connectsphere.repository.RoleRepository;
import com.connectsphere.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        log.info("Initializing ConnectSphere Seed Data...");

        Role userRole = roleRepository.findByName(RoleType.ROLE_USER)
                .orElseGet(() -> roleRepository.save(Role.builder().name(RoleType.ROLE_USER).build()));

        Role adminRole = roleRepository.findByName(RoleType.ROLE_ADMIN)
                .orElseGet(() -> roleRepository.save(Role.builder().name(RoleType.ROLE_ADMIN).build()));

        if (!userRepository.existsByUsername("admin")) {
            User admin = User.builder()
                    .username("admin")
                    .email("admin@connectsphere.com")
                    .password(passwordEncoder.encode("password123"))
                    .firstName("System")
                    .lastName("Administrator")
                    .bio("Platform Administrator for ConnectSphere Enterprise.")
                    .profilePictureUrl("/images/default-avatar.svg")
                    .coverPhotoUrl("/images/default-cover.svg")
                    .roles(Set.of(userRole, adminRole))
                    .enabled(true)
                    .accountNonLocked(true)
                    .emailVerified(true)
                    .build();
            userRepository.save(admin);
            log.info("Created default admin account: admin / password123");
        }

        if (!userRepository.existsByUsername("john_doe")) {
            User john = User.builder()
                    .username("john_doe")
                    .email("john@connectsphere.com")
                    .password(passwordEncoder.encode("password123"))
                    .firstName("John")
                    .lastName("Doe")
                    .bio("Senior Java Developer & Cloud Architect. Loving Spring Boot 3!")
                    .profilePictureUrl("/images/default-avatar.svg")
                    .coverPhotoUrl("/images/default-cover.svg")
                    .roles(Set.of(userRole))
                    .enabled(true)
                    .accountNonLocked(true)
                    .emailVerified(true)
                    .build();
            userRepository.save(john);
            log.info("Created default user account: john_doe / password123");
        }

        if (!userRepository.existsByUsername("jane_smith")) {
            User jane = User.builder()
                    .username("jane_smith")
                    .email("jane@connectsphere.com")
                    .password(passwordEncoder.encode("password123"))
                    .firstName("Jane")
                    .lastName("Smith")
                    .bio("UI/UX Designer & Frontend Evangelist.")
                    .profilePictureUrl("/images/default-avatar.svg")
                    .coverPhotoUrl("/images/default-cover.svg")
                    .roles(Set.of(userRole))
                    .enabled(true)
                    .accountNonLocked(true)
                    .emailVerified(true)
                    .build();
            userRepository.save(jane);
            log.info("Created default user account: jane_smith / password123");
        }
    }
}
