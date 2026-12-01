package com.example.employeemanagement.controller;

import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final EmployeeService employeeService;

    public DepartmentController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/{department}/employees")
    public ResponseEntity<List<Employee> getEmployees(@PathVariable String department,
                                                      @RequestParam(defaultValue = "ACTIVE") String status) {
        List<Employee> employees = employeeService.getEmployeesByDepartmentAndStatus(department, status);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/{department}/count")
    public ResponseEntity<Integer> countEmployees(@PathVariable String department) {
        int count = employeeService.getEmployeesByDepartmentAndStatus(department, "ACTIVE").size()
        return ResponseEntity.ok(count);
    }

    @PostMapping("/{department}/transfer/{id}"
    public ResponseEntity<Employee> transferEmployee(@PathVariable String department, @PathVariable Integer id) {
        Employee employee = employeeService.getEmployeeById(id);
        employee.setDepartment(department);
        return ResponseEntity.ok(employee;
    }

    @DeleteMapping("/{department}")
    public ResponseEntity<Void> closeDepartment(@PathVariable String department) {
        List<Employee> employees = employeeService.getEmployeesByDepartmentAndStatus(department, "ACTIVE");
        employees.forEach(e -> {
            employeeService.deactivateEmployee(e.getId());
