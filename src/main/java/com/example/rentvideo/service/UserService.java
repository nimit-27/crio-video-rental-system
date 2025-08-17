package com.example.rentvideo.service;

import com.example.rentvideo.domain.AppUser;
import com.example.rentvideo.domain.Role;
import com.example.rentvideo.dto.RegisterRequest;
import com.example.rentvideo.repo.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    public UserService(UserRepository userRepository, PasswordEncoder encoder) {
        this.userRepository = userRepository;
        this.encoder = encoder;
    }

    @Transactional
    public AppUser register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }
        Role role = Role.CUSTOMER;
        if (req.getRole() != null) {
            try { role = Role.valueOf(req.getRole().toUpperCase()); } catch (Exception ignored) {}
        }
        AppUser u = AppUser.builder()
                .email(req.getEmail())
                .passwordHash(encoder.encode(req.getPassword()))
                .firstName(req.getFirstName())
                .lastName(req.getLastName())
                .role(role)
                .build();
        return userRepository.save(u);
    }
}
