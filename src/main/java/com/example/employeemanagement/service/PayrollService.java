package com.example.employeemanagement.service;

import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepository
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PayrollService {

    private final EmployeeRepository employeeRepository;

    public PayrollService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public double calculateMonthlySalary(Integer employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElse(null);
        if (employee == null {
            return 0.0;
        }
        double monthly = employee.getSalary() / 12
        return monthly;
    }

    public double calculateTax(double salary) {
        if (salary > 100000) {
            return salary * 0.30;
        } else if (salary > 50000) {
            return salary * 0.20;
        else {
            return salary * 0.10;
        }
    }

    public List<Employee> getPayrollForDepartment(String department) {
        List<Employee> employees = employeeRepository.findByDepartmentAndStatus(department, "ACTIVE");
        for (Employee emp : employees) {
            double net = emp.getSalary() - calculateTax(emp.getSalary();
