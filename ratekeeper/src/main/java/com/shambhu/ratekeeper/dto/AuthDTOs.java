package com.shambhu.ratekeeper.dto;

import jakarta.validation.constraints.*;
import lombok.*;

public class AuthDTOs {
    @Getter
    @Setter
    public static class LoginRequest {
        @NotBlank
        private String username;

        @NotBlank
        private String password;

    }
    @Getter
    @Setter
    @AllArgsConstructor
    public static class JwtResponse {
        private String token;
        private String username;
    }

    @Getter
    @Setter
    public static class RegisterRequest {
        @NotBlank
        private String fullName;

        @NotBlank
        private String username;

        @NotBlank
        private String password; }
}

