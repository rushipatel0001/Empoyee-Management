package com.employee.dto;

import com.employee.entity.Role;
import lombok.Data;

import com.employee.entity.Role;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Data
public class RegisterRequest {

    @Size(min = 2, max = 50,message = "Please enter valid name")
    private String name;

    @Email(message = "Invalid Email")
    @NotBlank(message = "Please enter email")
    private String email;

    @Size(min = 5,max = 30, message = "Password must be minimum 5 characters")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{5,}$",
            message = "Password must contain at least one uppercase letter, one lowercase letter, one number, and one special character"
    )
    private String password;

    @NotNull(message = "Role is required")
    private Role role;

}
