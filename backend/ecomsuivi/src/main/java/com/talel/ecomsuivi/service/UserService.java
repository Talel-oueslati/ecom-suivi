package com.talel.ecomsuivi.service;

import com.talel.ecomsuivi.dto.UserRegisterRequest;
import com.talel.ecomsuivi.dto.UserLoginRequest;
import com.talel.ecomsuivi.dto.UserLoginResponse;
import com.talel.ecomsuivi.entity.Role;
import com.talel.ecomsuivi.entity.User;
import com.talel.ecomsuivi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService; // we’ll create this next
public User register(UserRegisterRequest request) {
    User user = User.builder()
            .firstName(request.getFirstName())
            .lastName(request.getLastName())
            .email(request.getEmail())
            .password(passwordEncoder.encode(request.getPassword()))
            .role(Role.CLIENT)  // <-- set default role here
            .build();
    return userRepository.save(user);
}

    public UserLoginResponse login(UserLoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

String token = jwtService.generateToken(user.getEmail());
        return new UserLoginResponse(token);
    }
}
