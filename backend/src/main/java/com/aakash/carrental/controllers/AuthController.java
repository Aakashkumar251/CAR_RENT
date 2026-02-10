package com.aakash.carrental.controllers;

import com.aakash.carrental.dto.SignupRequest;
import com.aakash.carrental.dto.UserDto;
import com.aakash.carrental.services.auth.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping(
            value = "/signup",
            consumes = "application/json",
            produces = "application/json"
    )
    public ResponseEntity<?> signup(@RequestBody SignupRequest request) {

        // 1️⃣ Check if email already exists
        if (authService.emailExists(request.getEmail())) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", "Email already registered"));
        }

        // 2️⃣ CALL SERVICE → THIS SAVES TO DB
        UserDto userDto = authService.registerCustomer(request);

        // 3️⃣ Return response
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userDto);
    }
}
