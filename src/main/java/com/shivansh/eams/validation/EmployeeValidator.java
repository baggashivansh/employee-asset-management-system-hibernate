package com.shivansh.eams.validation;

import com.shivansh.eams.entity.Employee;

public class EmployeeValidator {

    public static boolean validateEmployee(Employee employee) {

        if (employee == null) {
            System.out.println("Employee cannot be null");
            return false;
        }

        if (employee.getEmployeeName() == null ||
                employee.getEmployeeName().trim().isEmpty()) {
            System.out.println("Employee name cannot be empty");
            return false;
        }

        if (employee.getEmail() == null ||
                employee.getEmail().trim().isEmpty()) {
            System.out.println("Email cannot be empty");
            return false;
        }

        if (employee.getDepartment() == null ||
                employee.getDepartment().trim().isEmpty()) {
            System.out.println("Department cannot be empty");
            return false;
        }

        return true;
    }
}