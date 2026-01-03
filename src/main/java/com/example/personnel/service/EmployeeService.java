package com.example.personnel.service;

import com.example.personnel.dto.EmployeeRequest;
import com.example.personnel.entity.Employee;
import com.example.personnel.exception.ApiException;
import com.example.personnel.repo.EmployeeRepository;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public Employee create(EmployeeRequest req) {
        Employee e = new Employee();
        apply(e, req);
        e.setUpdatedAt(Instant.now());
        return repo.save(e);
    }

    public Employee update(Long id, EmployeeRequest req) {
        Employee e = repo.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "人员不存在"));
        apply(e, req);
        e.setUpdatedAt(Instant.now());
        return repo.save(e);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ApiException(HttpStatus.NOT_FOUND, "人员不存在");
        }
        repo.deleteById(id);
    }

    public Employee get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "人员不存在"));
    }

    public List<Employee> search(String name, String position, String gender,
                                 Integer minAge, Integer maxAge) {
        Specification<Employee> spec = (root, query, cb) -> cb.conjunction();

        if (name != null && !name.isBlank()) {
            spec = spec.and((root, query, cb) -> cb.like(root.get("name"), "%" + name.trim() + "%"));
        }
        if (position != null && !position.isBlank()) {
            spec = spec.and((root, query, cb) -> cb.like(root.get("position"), "%" + position.trim() + "%"));
        }
        if (gender != null && !gender.isBlank()) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("gender"), gender.trim()));
        }
        if (minAge != null) {
            spec = spec.and((root, query, cb) -> cb.ge(root.get("age"), minAge));
        }
        if (maxAge != null) {
            spec = spec.and((root, query, cb) -> cb.le(root.get("age"), maxAge));
        }

        return repo.findAll(spec);
    }

    private void apply(Employee e, EmployeeRequest req) {
        e.setName(req.name);
        e.setAge(req.age);
        e.setPosition(req.position);
        e.setPhone(req.phone);
        e.setEmail(req.email);
        e.setGender(req.gender);
    }
}

