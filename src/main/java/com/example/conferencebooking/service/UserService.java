package com.example.conferencebooking.service;


import com.example.conferencebooking.model.User;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {
    private final Map<String, User> usersByEmail = new HashMap<>();
    private int userCounter = 1;

    public User register(String name, String email, String password) {
        if (usersByEmail.containsKey(email)) return null;
        User user = new User(userCounter++, name, email, password);
        usersByEmail.put(email, user);
        return user;
    }

    public User login(String email, String password) {
        User user = usersByEmail.get(email);
        if (user != null && user.getPassword().equals(password)) return user;
        return null;
    }
}

