package org.core.workspace.common.config;

import lombok.RequiredArgsConstructor;
import org.core.workspace.common.entity.User;
import org.core.workspace.common.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DefaultUserSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setDisplayName("Commander");
            admin.setPasswordHash(passwordEncoder.encode("changeme"));
            userRepository.save(admin);
            System.out.println("⚠ Created default user 'admin' / 'changeme' — change this password.");
        }
    }
}