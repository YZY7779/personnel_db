package com.example.personnel.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EmployeeRequest {
    @NotBlank @Size(max = 50)
    public String name;

    public Integer age;

    @Size(max = 50)
    public String position;

    @Size(max = 30)
    public String phone;

    @Size(max = 120)
    public String email;

    @Size(max = 10)
    public String gender;
}
