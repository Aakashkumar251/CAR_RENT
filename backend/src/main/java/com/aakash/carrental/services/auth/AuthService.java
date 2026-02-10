package com.aakash.carrental.services.auth;

import com.aakash.carrental.dto.UserDto;
import com.aakash.carrental.dto.signupRequest;

public interface AuthService {

    UserDto createCustomer(signupRequest signuprequest);
    boolean checkIfUsernameExists(String username);

//    void hasCustomerWithEmail(String email);
}
