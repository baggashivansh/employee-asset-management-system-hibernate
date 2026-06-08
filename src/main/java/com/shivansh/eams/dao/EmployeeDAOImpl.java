package com.shivansh.eams.dao;

import com.shivansh.eams.entity.Employee;
import com.shivansh.eams.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class EmployeeDAOImpl implements EmployeeDAO {

    @Override
    public void saveEmployee(Employee employee) {

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            // DB modification hai isliye transaction start
            transaction = session.beginTransaction();

            // Employee database me save hoga
            session.persist(employee);

            // Changes permanently save
            transaction.commit();

            System.out.println("Employee Added Successfully!");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    @Override
    public Employee getEmployeeById(int employeeId) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            // Employee ID ke basis par record fetch hoga
            return session.get(Employee.class, employeeId);
        }
    }

    @Override
    public List<Employee> getAllEmployees() {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            // HQL query se sare employees fetch karenge
            return session.createQuery(
                    "FROM Employee",
                    Employee.class
            ).list();
        }
    }

    @Override
    public void updateEmployee(Employee employee) {

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            // Existing employee update hoga
            session.merge(employee);

            transaction.commit();

            System.out.println("Employee Updated Successfully!");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    @Override
    public void deleteEmployee(Employee employee) {

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            // Employee delete hoga
            session.remove(employee);

            transaction.commit();

            System.out.println("Employee Deleted Successfully!");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }
}