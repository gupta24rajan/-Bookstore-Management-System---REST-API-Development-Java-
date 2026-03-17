package com.rajan.bookstore.service;

import com.rajan.bookstore.dto.LoginRequest;
import com.rajan.bookstore.dto.RegisterRequest;

public interface UserService {
    String registerUser(RegisterRequest request);

    String loginUser(LoginRequest request);
}
