package com.shivansh.eams.main;

import com.shivansh.eams.dao.EmployeeDAOImpl;
import com.shivansh.eams.entity.Employee;

import java.time.LocalDate;

public class CreateEmployeeDemo {

    public static void main(String[] args) {

        // Employee object create kar rahe hain
        Employee employee = new Employee(
                "Abhay",
                "Abhay12@gmail.com",
                "IT",
                LocalDate.now()
        );

        EmployeeDAOImpl employeeDAO =
                new EmployeeDAOImpl();

        // Employee DB me save hoga
        employeeDAO.saveEmployee(employee);
    }
}