package com.shivansh.eams.main;

import com.shivansh.eams.dao.AssetDAOImpl;
import com.shivansh.eams.dao.EmployeeDAOImpl;
import com.shivansh.eams.entity.Asset;
import com.shivansh.eams.entity.Employee;

public class UpdateEmployeeDemo {

    public static void main(String[] args) {

        EmployeeDAOImpl employeeDAO =
                new EmployeeDAOImpl();

        AssetDAOImpl assetDAO =
                new AssetDAOImpl();

        // Employee fetch karenge
        Employee employee =
                employeeDAO.getEmployeeById(1);

        if (employee != null) {

            System.out.println("Before Update:");
            System.out.println(employee);

            // Department update kar rahe hain
            employee.setDepartment("Finance");

            employeeDAO.updateEmployee(employee);

            System.out.println("Department Updated!");
        }

        // Asset fetch karenge
        Asset asset =
                assetDAO.getAssetById(2);

        if (asset != null) {

            System.out.println();
            System.out.println("Before Asset Update:");
            System.out.println(asset);

            // Asset type update kar rahe hain
            asset.setAssetType("Best Laptop");

            assetDAO.updateAsset(asset);

            System.out.println("Asset Type Updated!");
        }
    }
}