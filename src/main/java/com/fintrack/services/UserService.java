package com.fintrack.services;

import com.fintrack.entity.User;

public interface UserService {
    User findByEmail(String email);
    User findByUuid(String uuid);
    boolean existsByEmail(String email);
    User findActiveByEmail(String email);
}
