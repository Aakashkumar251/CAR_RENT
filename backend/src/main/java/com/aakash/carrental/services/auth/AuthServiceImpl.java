package com.aakash.carrental.services.auth;

import com.aakash.carrental.dto.SignupRequest;
import com.aakash.carrental.dto.UserDto;
import com.aakash.carrental.entity.User;
import com.aakash.carrental.enums.UserRole;
import com.aakash.carrental.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Handles user registration logic
 */
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    @Override
    public UserDto registerCustomer(SignupRequest request) {

        // Create new user entity
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); // will hash later
        user.setRole(UserRole.CUSTOMER);

        // Save to database
        User savedUser = userRepository.save(user);

        // Convert entity to DTO
        UserDto dto = new UserDto();
        dto.setId(savedUser.getId());
        dto.setName(savedUser.getName());
        dto.setEmail(savedUser.getEmail());
        dto.setRole(savedUser.getRole());

        return dto;
    }

    @Override
    public boolean emailExists(String email) {
        return userRepository.findByEmail(email).isPresent();
    }
}
