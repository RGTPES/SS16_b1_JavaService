package org.example.ss16_b1_javaservice.controller;

import org.example.ss16_b1_javaservice.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    @GetMapping
    public List<Employee> getEmployees() {
        return List.of(
                new Employee(1L, "Nguyen Van An", 15000000.0),
                new Employee(2L, "Tran Thi Binh", 18000000.0),
                new Employee(3L, "Le Minh Cuong", 22000000.0)
        );
    }
}
