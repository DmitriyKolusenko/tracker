package com.raiteck.tracker.service;

import com.raiteck.tracker.entity.User;

public interface UserService {
    User loginUser(String userName, String userPass);
    User createUser(User user);
}