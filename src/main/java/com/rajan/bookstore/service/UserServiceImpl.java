package com.rajan.bookstore.service;

import com.rajan.bookstore.dto.LoginRequest;
import com.rajan.bookstore.dto.RegisterRequest;
import com.rajan.bookstore.entity.Role;
import com.rajan.bookstore.entity.User;
import com.rajan.bookstore.repository.UserRepository;

import com.rajan.bookstore.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Value("${app.security.max-admins}")
    private int maxAdmins;
    @Override
    public String registerUser(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }


        Role requestedRole = Role.valueOf(String.valueOf(request.getRole()));

        if (requestedRole == Role.ADMIN) {
            long adminCount = userRepository.countByRole(Role.ADMIN);
            if (adminCount >= maxAdmins) {
                throw new RuntimeException("Registration failed: Admin limit reached (Max 5).");
            }
        }


        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(requestedRole)
                .build();

        userRepository.save(user);

        return "User registered successfully";

    }

    @Override
    public String loginUser(LoginRequest request) {
        User user=userRepository.findByEmail(request.getEmail())
                .orElseThrow(()->new RuntimeException("User not found"));

        if(!passwordEncoder.matches(request.getPassword(),user.getPassword())){
            throw new RuntimeException("Invalid password");
        }
        return jwtService.generateToken(user.getEmail());
    }


}
