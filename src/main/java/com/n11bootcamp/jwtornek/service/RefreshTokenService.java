package com.n11bootcamp.jwtornek.service;

import com.n11bootcamp.jwtornek.entity.RefreshToken;
import com.n11bootcamp.jwtornek.repository.AppUserRepository;
import com.n11bootcamp.jwtornek.repository.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenService {

    // Refresh Token süresini belirliyoruz (Örn: 7 gün)
    // Hesaplanışı: 7 gün * 24 saat * 60 dk * 60 sn * 1000 ms
    private final Long REFRESH_TOKEN_DURATION_MS = 7L * 24 * 60 * 60 * 1000;

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Autowired
    private AppUserRepository appUserRepository;

    public RefreshToken createRefreshToken(Long userId) {
        RefreshToken refreshToken = new RefreshToken();

        refreshToken.setUser(appUserRepository.findById(userId).get());

        refreshToken.setExpiryDate(Instant.now().plusMillis(REFRESH_TOKEN_DURATION_MS));

        refreshToken.setToken(UUID.randomUUID().toString());

        return refreshTokenRepository.save(refreshToken);
    }

    public Optional<RefreshToken> findByToken(String token) {
        return refreshTokenRepository.findByToken(token);
    }

    public RefreshToken verifyExpiration(RefreshToken token) {
        if (token.getExpiryDate().compareTo(Instant.now()) < 0) {
            refreshTokenRepository.delete(token);

            throw new RuntimeException("Refresh token süresi dolmuş. Lütfen tekrar login olun.");
        }
        // Eğer süre dolmamışsa token'ı aynen geri döndürüyoruz (İşleme devam et anlamında)
        return token;
    }
}