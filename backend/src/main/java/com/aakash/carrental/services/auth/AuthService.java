package com.aakash.carrental.services.auth;

import com.aakash.carrental.dto.SignupRequest;
import com.aakash.carrental.dto.UserDto;

/**
 * Authentication related business logic
 */
public interface AuthService {

    UserDto registerCustomer(SignupRequest request);

    boolean emailExists(String email);
}
