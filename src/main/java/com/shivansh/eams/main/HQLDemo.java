package com.shivansh.eams.main;

import com.shivansh.eams.entity.Employee;
import com.shivansh.eams.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class HQLDemo {

    public static void main(String[] args) {

        // Session open kar rahe hain DB operations ke liye
        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            System.out.println("===== ALL EMPLOYEES =====");

            // HQL Query
            // Employee entity se saare records fetch karega
            List<Employee> employees =
                    session.createQuery(
                            "FROM Employee",
                            Employee.class
                    ).list();

            // Fetched employees display karenge
            for (Employee employee : employees) {
                System.out.println(employee);
            }

            System.out.println();

            System.out.println("===== EMPLOYEE COUNT =====");

            // HQL Aggregate Query
            // Total employees count karega
            Long count =
                    session.createQuery(
                            "SELECT COUNT(e) FROM Employee e",
                            Long.class
                    ).uniqueResult();

            System.out.println("Total Employees : " + count);

        } catch (Exception e) {

            // Agar koi exception aaye to print kar do
            e.printStackTrace();
        }
    }
}