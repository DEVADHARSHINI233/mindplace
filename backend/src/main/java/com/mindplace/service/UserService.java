package com.mindplace.service;

import com.mindplace.model.User;
import com.mindplace.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User registerUser(String fullName, String email, String password) {
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email is already registered.");
        }
        String hashed = PasswordUtils.hashPassword(password);
        User user = new User(fullName, email, hashed);
        return userRepository.save(user);
    }

    public Optional<User> loginUser(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (PasswordUtils.checkPassword(password, user.getPassword())) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }

    public User getOrCreateGuestUser() {
        return userRepository.findByEmail("guest@mindplace.com")
                .orElseGet(() -> {
                    User guest = new User("Guest Student", "guest@mindplace.com", PasswordUtils.hashPassword("guest123"));
                    return userRepository.save(guest);
                });
    }
}
