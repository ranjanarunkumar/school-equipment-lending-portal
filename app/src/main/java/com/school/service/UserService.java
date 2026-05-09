package com.school.service;

import com.school.model.User;
import com.school.repository.UserRepository;
import com.school.util.ValidationUtil;
import com.school.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.sql.SQLException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User authenticate(String username, String password) throws SQLException, NoSuchAlgorithmException {
        if (username == null || password == null) {
            return null;
        }

        User user = userRepository.findByUsername(username);
        if (user != null && PasswordUtil.verifyPassword(password, user.getPassword())) {
            return user;
        }
        return null;
    }

    public User registerUser(String username, String email, String password) throws SQLException, NoSuchAlgorithmException {
        // Validate inputs
        ValidationUtil.validateUsername(username);
        ValidationUtil.validatePassword(password);
        ValidationUtil.validateEmail(email);

        // Check if user already exists
        User existingUser = userRepository.findByUsername(username);
        if (existingUser != null) {
            throw new IllegalArgumentException("Username already exists");
        }

        // Hash password
        String hashedPassword = PasswordUtil.hashPassword(password);

        User newUser = new User();
        newUser.setUsername(username);
        newUser.setEmail(email != null ? email : "");
        newUser.setPassword(hashedPassword);
        newUser.setRole("user");

        return userRepository.save(newUser);
    }

    public User getUserById(Long id) throws SQLException {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }
        return userRepository.findById(id);
    }

    public List<User> getAllUsers() throws SQLException {
        return userRepository.findAll();
    }

    public void deleteUser(Long id) throws SQLException {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }
        userRepository.deleteById(id);
    }
}