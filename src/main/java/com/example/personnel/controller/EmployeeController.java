package com.example.personnel.controller;

import com.example.personnel.dto.EmployeeRequest;
import com.example.personnel.dto.EmployeeResponse;
import com.example.personnel.entity.Employee;
import com.example.personnel.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // 新增人员
    @PostMapping
    public EmployeeResponse create(@Valid @RequestBody EmployeeRequest req) {
        Employee e = service.create(req);
        return EmployeeResponse.from(e);
    }

    // 修改人员
    @PutMapping("/{id}")
    public EmployeeResponse update(@PathVariable("id") Long id,
                                   @Valid @RequestBody EmployeeRequest req) {
        Employee e = service.update(id, req);
        return EmployeeResponse.from(e);
    }

    // 删除人员：返回 204 No Content 更符合 REST 习惯
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // 根据 ID 获取人员
    @GetMapping("/{id}")
    public EmployeeResponse get(@PathVariable("id") Long id) {
        return EmployeeResponse.from(service.get(id));
    }

    // 条件查询（支持任意组合条件）
    @GetMapping
    public List<EmployeeResponse> search(
            @RequestParam(name = "name", required = false) String name,
            @RequestParam(name = "position", required = false) String position,
            @RequestParam(name = "gender", required = false) String gender,
            @RequestParam(name = "minAge", required = false) Integer minAge,
            @RequestParam(name = "maxAge", required = false) Integer maxAge
    ) {
        return service.search(name, position, gender, minAge, maxAge)
                .stream()
                .map(EmployeeResponse::from)
                .toList();
    }
}
