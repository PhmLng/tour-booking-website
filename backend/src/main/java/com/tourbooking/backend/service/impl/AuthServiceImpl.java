package com.tourbooking.backend.service.impl;

import com.tourbooking.backend.dto.auth.AuthResponse;
import com.tourbooking.backend.dto.user.UserCreationRequest;
import com.tourbooking.backend.dto.user.UserLoginRequest;
import com.tourbooking.backend.dto.user.UserResponse;
import com.tourbooking.backend.enums.Role;
import com.tourbooking.backend.entity.User;
import com.tourbooking.backend.exception.DuplicateException;
import com.tourbooking.backend.mapper.UserMapper;
import com.tourbooking.backend.repository.UserRepository;
import com.tourbooking.backend.security.JwtService;
import com.tourbooking.backend.service.AuthService;
import com.tourbooking.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final UserRepository userRepository;
    private final JwtService jwtService;


    @Override
    public AuthResponse login(UserLoginRequest userLoginRequest) {
        User user = userRepository.findByUsername(userLoginRequest.getUsername()).orElseThrow(() -> new UsernameNotFoundException(userLoginRequest.getUsername()));
        if (!passwordEncoder.matches(userLoginRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Incorrect password");
        }
        return AuthResponse.builder()
                .accessToken(jwtService.generateAccessToken(user))
                .refreshToken(jwtService.generateRefreshToken(user))
                .userResponse(userMapper.toUserResponse(user))
                .build();
    }

    @Override
    public UserResponse register(UserCreationRequest userCreationRequest) {
        return null;
    }
}
