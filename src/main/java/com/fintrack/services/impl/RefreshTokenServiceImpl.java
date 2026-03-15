package com.fintrack.services.impl;

import com.fintrack.Exception.UnauthorizedException;
import com.fintrack.entity.RefreshToken;
import com.fintrack.repository.RefreshTokenRepository;
import com.fintrack.services.RefreshTokenService;
import org.springframework.beans.factory.annotation.Autowired;

public class RefreshTokenServiceImpl implements RefreshTokenService {
    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Override
    public RefreshToken findByToken(String token) {
        return refreshTokenRepository.findByToken(token).orElseThrow(()->new UnauthorizedException("Unauthorized User"));
    }

    @Override
    public void revokeAllByUserId(long userId) {
       refreshTokenRepository.revokedAllByUserId(userId);
    }

    @Override
    public void deleteExpiredAndRevoked() {
      refreshTokenRepository.deleteExpiredAndRevoked();
    }
}
