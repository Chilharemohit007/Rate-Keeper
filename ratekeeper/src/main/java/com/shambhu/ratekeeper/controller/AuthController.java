package com.shambhu.ratekeeper.controller;

import com.shambhu.ratekeeper.auth.JwtService;
import com.shambhu.ratekeeper.domain.entity.*;
import com.shambhu.ratekeeper.domain.repository.AppUserRepository;
import com.shambhu.ratekeeper.dto.AuthDTOs.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.Set;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authManager;

    private final JwtService jwtService;

    private final AppUserRepository userRepo;

    private final PasswordEncoder encoder;

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody @Validated LoginRequest
                                                     req){
        Authentication auth = authManager.authenticate(new
                UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
        String token = jwtService.generate(req.getUsername());
        return ResponseEntity.ok(new JwtResponse(token, req.getUsername()));
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody @Validated RegisterRequest req){
        if(userRepo.existsByUsername(req.getUsername())) return
                ResponseEntity.badRequest().build();
        AppUser user = AppUser.builder()
                .fullName(req.getFullName())
                .username(req.getUsername())
                .password(encoder.encode(req.getPassword()))
                .roles(Set.of(Role.STAFF))
                .build();
        userRepo.save(user);
        return ResponseEntity.ok().build();
    }
}

