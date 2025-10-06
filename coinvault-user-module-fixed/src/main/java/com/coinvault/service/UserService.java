
package com.coinvault.service;

import com.coinvault.entity.User;
import com.coinvault.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(String fullName, String email, String rawPassword) throws IllegalArgumentException {
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already registered");
        }
        String hashed = passwordEncoder.encode(rawPassword);
        User u = new User(fullName, email, hashed);
        return userRepository.save(u);
    }

    public Optional<User> authenticate(String email, String rawPassword) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isEmpty()) return Optional.empty();
        User u = userOpt.get();
        if (passwordEncoder.matches(rawPassword, u.getPasswordHash())) {
            return Optional.of(u);
        } else {
            return Optional.empty();
        }
    }

    public boolean initiatePasswordReset(String email) {
        // In production: generate token, save, email link.
        // Here we just simulate: return true if user exists.
        return userRepository.findByEmail(email).isPresent();
    }

    public boolean updatePassword(String email, String newRawPassword) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isEmpty()) return false;
        User u = userOpt.get();
        u.setPasswordHash(passwordEncoder.encode(newRawPassword));
        userRepository.save(u);
        return true;
    }
}
