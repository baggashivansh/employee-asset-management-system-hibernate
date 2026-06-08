package com.shivansh.eams.main;

import com.shivansh.eams.dao.AssetDAOImpl;
import com.shivansh.eams.dao.EmployeeDAOImpl;
import com.shivansh.eams.entity.Asset;
import com.shivansh.eams.entity.Employee;

import java.time.LocalDate;

public class AssignAssetDemo {

    public static void main(String[] args) {

        EmployeeDAOImpl employeeDAO =
                new EmployeeDAOImpl();

        AssetDAOImpl assetDAO =
                new AssetDAOImpl();

        // Employee fetch karenge
        Employee employee =
                employeeDAO.getEmployeeById(6);

        if (employee == null) {

            System.out.println("Employee Not Found!");
            return;
        }

        Asset asset = new Asset(
                "Iphone Pro Max",
                "Mobile",
                LocalDate.now()
        );

        // Asset employee ko assign kar rahe hain
        asset.setEmployee(employee);

        assetDAO.saveAsset(asset);
    }
}