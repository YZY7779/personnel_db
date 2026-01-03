package com.example.personnel.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequest {
    @NotBlank @Size(min = 3, max = 50)
    public String username;

    @NotBlank @Size(min = 6, max = 60)
    public String password;

    @NotBlank @Email
    public String email;
}
