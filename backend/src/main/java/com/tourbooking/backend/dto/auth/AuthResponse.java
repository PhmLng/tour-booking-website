package com.tourbooking.backend.dto.auth;

import com.tourbooking.backend.dto.user.UserResponse;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponse {
    private String accessToken;
    private String refreshToken;
    private UserResponse userResponse;
}
