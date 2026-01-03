package com.example.personnel.service;
import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import com.example.personnel.dto.*;
import com.example.personnel.entity.User;
import com.example.personnel.exception.ApiException;
import com.example.personnel.repo.UserRepository;
import com.example.personnel.security.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepo, PasswordEncoder encoder,
                       AuthenticationManager authManager, JwtUtil jwtUtil) {
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
    }

    public void register(RegisterRequest req) {
        if (userRepo.existsByUsername(req.username)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "用户名已存在");
        }
        if (userRepo.existsByEmail(req.email)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "邮箱已存在");
        }
        User u = new User(req.username, encoder.encode(req.password), req.email);
        userRepo.save(u);
    }

    public AuthResponse login(LoginRequest req) {
        try {
            Authentication auth = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.username, req.password)
            );
            if (auth.isAuthenticated()) {
                String token = jwtUtil.generateToken(req.username);
                return new AuthResponse(token, req.username);
            }
            throw new ApiException(HttpStatus.UNAUTHORIZED, "用户名或密码错误");
        } catch (BadCredentialsException e) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "用户名或密码错误");
        }
    }
}
