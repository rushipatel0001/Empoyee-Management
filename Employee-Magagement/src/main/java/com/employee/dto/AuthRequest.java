package com.employee.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthRequest {

    @Email(message = "Invalid Email")
    @NotBlank(message = "Please enter email")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

}
