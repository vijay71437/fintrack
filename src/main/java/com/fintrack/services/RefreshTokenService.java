package com.fintrack.services;

import com.fintrack.entity.RefreshToken;

public interface RefreshTokenService {
    RefreshToken findByToken(String token);
    void revokeAllByUserId(long userId);
    void deleteExpiredAndRevoked();
}
