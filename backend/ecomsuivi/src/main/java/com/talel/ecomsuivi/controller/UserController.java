package com.talel.ecomsuivi.controller;

import com.talel.ecomsuivi.dto.UserRegisterRequest;
import com.talel.ecomsuivi.dto.UserLoginRequest;
import com.talel.ecomsuivi.dto.UserLoginResponse;
import com.talel.ecomsuivi.entity.User;
import com.talel.ecomsuivi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody UserRegisterRequest request) {
        return ResponseEntity.ok(userService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<UserLoginResponse> login(@RequestBody UserLoginRequest request) {
        return ResponseEntity.ok(userService.login(request));
    }
}
