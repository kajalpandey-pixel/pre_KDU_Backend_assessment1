package com.company.audit;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = Employee.getSampleData();

        List<Employee> highEarningEngineers =
                EmployeeFilter.filterEmployees(
                        employees,
                        e -> e.getSalary() > 70000 && e.getDepartment().equals("ENGINEERING")
                );

        System.out.println("Answer to first q, High earning Engineers");
        highEarningEngineers.forEach(System.out::println);

        List<String> report = EmployeeFilter.report(employees);
        System.out.println("\nStandardized Names:");
        report.forEach(System.out::println);

        double total = EmployeeFilter.annualSalaryBudget(employees);
        System.out.println("\nTotal Salary Budget: " + total);
    }
}
