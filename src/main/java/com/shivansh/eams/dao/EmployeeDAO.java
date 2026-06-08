package com.shivansh.eams.dao;

import com.shivansh.eams.entity.Employee;

import java.util.List;

public interface EmployeeDAO {

    // Create Employee
    void saveEmployee(Employee employee);

    // Employee ID se employee fetch karega
    Employee getEmployeeById(int employeeId);

    // Sare employees fetch karega
    List<Employee> getAllEmployees();

    // Existing employee update karega
    void updateEmployee(Employee employee);

    // Employee delete karega
    void deleteEmployee(Employee employee);
}