package com.aakash.carrental.dto;

import lombok.Data;

/**
 * DTO used to receive signup data from frontend
 * Example JSON:
 * {
 *   "name": "Durgama",
 *   "email": "durgama@gmail.com",
 *   "password": "durgama"
 * }
 */
@Data
public class SignupRequest {

    private String name;
    private String email;
    private String password;
}
