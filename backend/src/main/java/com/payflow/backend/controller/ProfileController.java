package com.payflow.backend.controller;

import com.payflow.backend.entity.User;
import com.payflow.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "*")
public class ProfileController {

    @Autowired
    private UserService userService;

    // Get Profile
    @GetMapping("/{id}")
    public User getProfile(@PathVariable Long id) {
        return userService.getProfile(id);
    }

    // Update Profile
    @PutMapping("/update/{id}")
    public String updateProfile(@PathVariable Long id, @RequestBody User user) {
        User updated = userService.updateProfile(id, user);

        if (updated != null) {
            return "Profile updated successfully";
        } else {
            return "User not found";
        }
    }
}