package com.aakash.carrental.entity;

import com.aakash.carrental.enums.UserRole;
import jakarta.persistence.*;
import lombok.Data;

/**
 * Represents a user stored in database
 */
@Entity
@Table(name = "users") // avoid SQL keyword "user"
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private UserRole role;
}
