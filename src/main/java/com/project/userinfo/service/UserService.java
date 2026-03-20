package com.project.userinfo.service;

import com.project.userinfo.config.JwtUtils;
import com.project.userinfo.model.Users;
import com.project.userinfo.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    public Users registerUser(Users user) {
        user.setUserPassword(passwordEncoder.encode(user.getUserPassword()));
        return userRepository.save(user);
    }

    public Users findByUserName(String userName) {
        return userRepository.findByUserName(userName);
    }

    public String generateToke(String username) throws Exception {
        try {
            return jwtUtils.generateToken(username);
        } catch(Exception e) {
            throw new Exception("User is not valid");
        }
    }

    public Users findByUserId(Long id) {
        return userRepository.findById(id).orElse(null);
    }
}
