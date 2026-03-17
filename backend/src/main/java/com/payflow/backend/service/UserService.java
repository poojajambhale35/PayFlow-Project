package com.payflow.backend.service;

import com.payflow.backend.entity.User;
import com.payflow.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Register
    public User register(User user) {
        return userRepository.save(user);
    }

    // Login
    public User login(String email, String password) {
        Optional<User> user = userRepository.findByEmail(email);

        if (user.isPresent() && user.get().getPassword().equals(password)) {
            return user.get();
        }
        return null;
    }
 // Get Profile
    public User getProfile(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // Update Profile
    public User updateProfile(Long id, User updatedUser) {
        User user = userRepository.findById(id).orElse(null);

        if (user != null) {
            user.setName(updatedUser.getName());
            user.setPhone(updatedUser.getPhone());
            user.setEmail(updatedUser.getEmail());
            return userRepository.save(user);
        }
        return null;
    }
}