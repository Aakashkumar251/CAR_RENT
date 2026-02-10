package com.aakash.carrental.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Generic API response
 * Used for success / error messages
 */
@Data
@AllArgsConstructor
public class ApiResponse {
    private String message;
}
