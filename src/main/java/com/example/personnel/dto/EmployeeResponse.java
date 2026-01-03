package com.example.personnel.dto;

import com.example.personnel.entity.Employee;
import java.time.Instant;

public class EmployeeResponse {
    public Long id;
    public String name;
    public Integer age;
    public String position;
    public String phone;
    public String email;
    public String gender;
    public Instant createdAt;
    public Instant updatedAt;

    public static EmployeeResponse from(Employee e) {
        EmployeeResponse r = new EmployeeResponse();
        r.id = e.getId();
        r.name = e.getName();
        r.age = e.getAge();
        r.position = e.getPosition();
        r.phone = e.getPhone();
        r.email = e.getEmail();
        r.gender = e.getGender();
        r.createdAt = e.getCreatedAt();
        r.updatedAt = e.getUpdatedAt();
        return r;
    }
}
