package com.aakash.carrental.dto;

import com.aakash.carrental.enums.UserRole;
import lombok.Data;

/**
 * DTO returned to frontend.
 * NEVER expose password here.
 */
@Data
public class UserDto {

    private Long id;
    private String name;
    private String email;
    private UserRole role;
}
