package com.fintrack.services.impl;

import com.fintrack.Exception.ResourceNotFoundException;
import com.fintrack.entity.User;
import com.fintrack.repository.UserRepository;
import com.fintrack.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public User findByEmail(String email) {
        User user=userRepository.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("User not found"+email));
        return user;
    }

    @Override
    public User findByUuid(String uuid) {
        User user=userRepository.findByUuid(uuid).orElseThrow(()->new ResourceNotFoundException("User not found!"));
        return user;
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public User findActiveByEmail(String email) {
        User user=userRepository.findActiveByEmail(email).orElseThrow(()->new ResourceNotFoundException("User is not found or inActive"));
        return user;
    }
}
