package com.electronics.user.service;

import com.electronics.user.dto.*;
import com.electronics.user.entity.*;
import com.electronics.user.repository.UserRepository;
import com.electronics.user.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public void register(RegisterRequest request) {
        User user = new User();
        user.setEmail(request.email());
        user.setFullName(request.fullName());
        user.setPassword(encoder.encode(request.password()));
        Role role = new Role();
        role.setName(RoleType.USER);
        user.setRoles(Set.of(role));
        userRepository.save(user);
    }

    public AuthResponse login(AuthRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
        if (!encoder.matches(request.password(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        return new AuthResponse(jwtService.generate(user.getEmail(), Map.of("roles", user.getRoles().stream().map(r -> r.getName().name()).toList())));
    }
}
