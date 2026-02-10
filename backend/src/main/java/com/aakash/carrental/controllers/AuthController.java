package com.aakash.carrental.controllers;

import com.aakash.carrental.dto.UserDto;
import com.aakash.carrental.dto.signupRequest;
import com.aakash.carrental.repository.UserRepo;
import com.aakash.carrental.services.auth.AuthService;
import com.aakash.carrental.services.auth.AuthServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    @PostMapping("/sign")
    public ResponseEntity<?> signup(@RequestBody signupRequest signuprequest) {
         if(authService.checkIfUsernameExists(signuprequest.getEmail()) )
                return new ResponseEntity<>("already exisit", HttpStatus.NOT_ACCEPTABLE);
        UserDto createCustomerDto= authService.createCustomer(signuprequest);
      if(createCustomerDto==null)return new ResponseEntity<>("cutomer not created", HttpStatus.BAD_REQUEST);
      return new ResponseEntity<>(createCustomerDto, HttpStatus.OK);
    }
}
