package com.shivansh.eams.main;

import com.shivansh.eams.dao.EmployeeDAOImpl;
import com.shivansh.eams.entity.Employee;

public class DeleteEmployeeDemo {

    public static void main(String[] args) {

        EmployeeDAOImpl employeeDAO =
                new EmployeeDAOImpl();

        // Employee fetch karenge
        Employee employee =
                employeeDAO.getEmployeeById(4);

        if (employee != null) {

            System.out.println("Deleting Employee:");
            System.out.println(employee);

            employeeDAO.deleteEmployee(employee);

        } else {

            System.out.println("Employee Not Found!");
        }
    }
}