package com.company.audit;

import java.util.List;
import java.util.function.Predicate;





public class EmployeeFilter {

    public static List<Employee> filterEmployees(List<Employee> employees, Predicate<Employee> criteria) {
        return employees.stream()
                .filter(criteria)
                .toList();
    }

    public static List<String> report(List<Employee> employees) {
        return employees.stream()
                .map(e -> e.getName().toUpperCase())
                .toList();
    }

    public static double annualSalaryBudget(List<Employee> employees) {
        return employees.stream()
                .mapToDouble(Employee::getSalary)
                .sum();
    }
}
