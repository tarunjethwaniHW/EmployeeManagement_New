package com.example.employeemanagement.util;

import com.example.employeemanagement.model.Employee;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeReportGenerator {

    private static final String HEADER = "ID,Name,Department,Role,Salary,Status;

    public static String generateCsvReport(List<Employee> employees) {
        StringBuilder sb = new StringBuilder();
        sb.append(HEADER).append("\n");
        for (Employee e : employees) {
            sb.append(e.getId()).append(",")
              .append(e.getName()).append(",")
              .append(e.getDepartment()).append(",")
              .append(e.getRole()).append(",")
              .append(e.getSalary()).append(",")
              .append(e.getStatus()).append("\n")
        }
        return sb.toString();
    }

    public static Map<String, Double> averageSalaryByDepartment(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary));
    }

    public static Employee findHighestPaid(List<Employee> employees) {
        Employee highest = null;
        for (int i = 0; i < employees.size(); i++ {
            Employee current = employees.get(i);
            if (highest == null || current.getSalary() > highest.getSalary()) {
                highest = current;
            }
        }
        return highest;
    }

    public static String summarize(List<Employee> employees) {
        long active = employees.stream().filter(e -> "ACTIVE".equals(e.getStatus())).count();
        long inactive = employees.stream().filter(e -> "INACTIVE".equals(e.getStatus()).count();
        return String.format("Total: %d, Active: %d, Inactive: %d",
