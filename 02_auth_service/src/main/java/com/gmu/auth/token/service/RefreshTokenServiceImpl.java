package com.gmu.auth.token.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gmu.auth.exceptions.UnauthorizedException;
import com.gmu.auth.token.entity.RefreshToken;
import com.gmu.auth.token.repo.RefreshTokenRepository;
import com.gmu.auth.users.entity.Users;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class RefreshTokenServiceImpl
        implements IRefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    private static final long REFRESH_TOKEN_DAYS = 30;

    @Override
    public RefreshToken createToken(Users user) {

        String token = UUID.randomUUID().toString();

        RefreshToken refreshToken =
                RefreshToken.builder()
                        .token(token)
                        .user(user)
                        .expiryDate(
                                LocalDateTime.now()
                                        .plusDays(
                                                REFRESH_TOKEN_DAYS))
                        .revoked(false)
                        .expired(false)
                        .build();

        return refreshTokenRepository.save(refreshToken);
    }

    @Override
    @Transactional(readOnly = true)
    public RefreshToken validateToken(String token) {

        RefreshToken refreshToken =
                refreshTokenRepository
                        .findByTokenWithUser(token)
                        .orElseThrow(() ->
                                new UnauthorizedException(
                                        "Invalid refresh token"));

        if (refreshToken.isRevoked()) {

            throw new UnauthorizedException(
                    "Refresh token revoked");
        }

        if (refreshToken.isExpired()) {

            throw new UnauthorizedException(
                    "Refresh token expired");
        }

        if (refreshToken.getExpiryDate()
                .isBefore(LocalDateTime.now())) {

            throw new UnauthorizedException(
                    "Refresh token expired");
        }

        return refreshToken;
    }

    @Override
    public void revokeToken(String token) {

        refreshTokenRepository
                .findByToken(token)
                .ifPresent(refreshToken -> {
                    refreshToken.setRevoked(true);
                    refreshTokenRepository.save(
                            refreshToken);
                });
    }

    @Override
    public void revokeAllTokens(Long userId) {

        List<RefreshToken> tokens =
                refreshTokenRepository
                        .findByUserId(userId);

        for (RefreshToken token : tokens) {

            token.setRevoked(true);
        }

        refreshTokenRepository.saveAll(tokens);
    }
}