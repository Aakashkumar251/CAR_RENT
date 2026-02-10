package com.aakash.carrental.services.auth;

import com.aakash.carrental.dto.UserDto;
import com.aakash.carrental.dto.signupRequest;
import com.aakash.carrental.entity.User;
import com.aakash.carrental.enums.UserRole;
import com.aakash.carrental.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepo userRepo;

    public UserDto createCustomer(signupRequest signuprequest){
       User user=new User();
       user.setEmail(signuprequest.getEmail());
       user.setPassword(signuprequest.getPassword());
       user.setName(signuprequest.getName());
       user.setRole(UserRole.customer);
       User createUser=userRepo.save(user);
       UserDto userDto=new UserDto();
       userDto.setId(createUser.getId());

        return userDto;
    }

    @Override
    public boolean checkIfUsernameExists(String email) {
        return userRepo.findByEmail(email).isPresent();
    }
}
