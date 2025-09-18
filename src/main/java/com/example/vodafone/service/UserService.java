package com.example.vodafone.service;

import com.example.vodafone.dto.*;
import com.example.vodafone.model.User;
import com.example.vodafone.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder;

    public UserResponse register(RegisterRequest req) {
        if (repo.existsByEmail(req.email())){
            throw new IllegalArgumentException("Email in use");
        }

        if (repo.existsByUsername(req.username())
        ) throw new IllegalArgumentException("Username in use");

        User user = User.builder()
                .firstName(req.firstName())
                .lastName(req.lastName())
                .email(req.email())
                .phone(req.phone())
                .username(req.username())
                .passwordHash(encoder.encode(req.password()))
                .build();

        user = repo.save(user);
        return toResponse(user);
    }

    public UserResponse login(LoginRequest req) {
        var user = repo.findByUsername(req.usernameOrEmail())
                .or(() -> repo.findByEmail(req.usernameOrEmail()))
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (!encoder.matches(req.password(), user.getPasswordHash()))
            throw new IllegalArgumentException("Invalid credentials");

        return toResponse(user); // MVP: return user info; later return JWT
    }

    public UserResponse get(Long id) {
        var user = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Not found"));
        return toResponse(user);
    }

    private UserResponse toResponse(User u) {
        return new UserResponse(
                u.getId(),
                u.getFirstName(),
                u.getLastName(),
                u.getEmail(),
                u.getPhone(),
                u.getUsername()
        );
    }


}
