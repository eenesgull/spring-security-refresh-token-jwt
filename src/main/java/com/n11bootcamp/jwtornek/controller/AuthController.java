package com.n11bootcamp.jwtornek.controller;

import com.n11bootcamp.jwtornek.auth.TokenManager;
import com.n11bootcamp.jwtornek.entity.AppUser;
import com.n11bootcamp.jwtornek.entity.RefreshToken;
import com.n11bootcamp.jwtornek.repository.AppUserRepository;
import com.n11bootcamp.jwtornek.request.LoginRequest;
import com.n11bootcamp.jwtornek.request.TokenRefreshRequest;
import com.n11bootcamp.jwtornek.response.JwtResponse;
import com.n11bootcamp.jwtornek.service.RefreshTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    @Autowired private TokenManager tokenManager;
    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private RefreshTokenService refreshTokenService;
    @Autowired private AppUserRepository appUserRepository;

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest loginRequest) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

        String accessToken = tokenManager.generateToken(loginRequest.getUsername());

        AppUser user = appUserRepository.findByUsername(loginRequest.getUsername()).get();
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user.getId());

        return ResponseEntity.ok(new JwtResponse(accessToken, refreshToken.getToken()));
    }

    @PostMapping("/refresh")
    public ResponseEntity<JwtResponse> refreshtoken(@RequestBody TokenRefreshRequest request) {
        String requestRefreshToken = request.getRefreshToken();

        RefreshToken refreshToken = refreshTokenService.findByToken(requestRefreshToken)
                .orElseThrow(() -> new RuntimeException("Refresh token veritabanında bulunamadı!"));

        refreshTokenService.verifyExpiration(refreshToken);

        AppUser user = refreshToken.getUser();
        String newAccessToken = tokenManager.generateToken(user.getUsername());

        return ResponseEntity.ok(new JwtResponse(newAccessToken, refreshToken.getToken()));
    }
}