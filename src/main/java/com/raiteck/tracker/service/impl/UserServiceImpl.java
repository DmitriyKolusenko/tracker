package com.raiteck.tracker.service.impl;

import com.raiteck.tracker.entity.User;
import com.raiteck.tracker.repository.UserRepository;
import com.raiteck.tracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public User loginUser(String userName, String userPass) {
        User user = userRepository.findByUserName(userName)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getUserPass().equals(userPass)) {
            throw new RuntimeException("Invalid credentials");
        }
        return user;
    }

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }
}