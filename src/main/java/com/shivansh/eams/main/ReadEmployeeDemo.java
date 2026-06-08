package com.shivansh.eams.main;

import com.shivansh.eams.dao.EmployeeDAOImpl;
import com.shivansh.eams.entity.Asset;
import com.shivansh.eams.entity.Employee;

import java.util.List;

public class ReadEmployeeDemo {

    public static void main(String[] args) {

        EmployeeDAOImpl employeeDAO =
                new EmployeeDAOImpl();

        System.out.println("===== ALL EMPLOYEES =====");

        List<Employee> employees =
                employeeDAO.getAllEmployees();

        for (Employee employee : employees) {

            System.out.println(employee);

            // Assigned assets count
            System.out.println(
                    "Total Assets : "
                            + employee.getAssets().size()
            );

            System.out.println("----------------------");
        }

        System.out.println();
        System.out.println("===== EMPLOYEE DETAILS =====");

        Employee employee =
                employeeDAO.getEmployeeById(6);

        if (employee != null) {

            System.out.println(employee);

            System.out.println();
            System.out.println("Assigned Assets:");

            for (Asset asset : employee.getAssets()) {

                System.out.println(asset);
            }

        } else {

            System.out.println("Employee Not Found!");
        }
    }
}