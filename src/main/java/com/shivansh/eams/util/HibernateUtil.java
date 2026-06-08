package com.shivansh.eams.util;

import com.shivansh.eams.entity.Asset;
import com.shivansh.eams.entity.Employee;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    // Pure application me ek hi SessionFactory create karenge
    private static SessionFactory sessionFactory;

    static {

        try {

            // Hibernate configuration load karega
            Configuration configuration = new Configuration();

            configuration.configure("hibernate.cfg.xml");

            // Hibernate ko entities register kar rahe hain
            configuration.addAnnotatedClass(Employee.class);
            configuration.addAnnotatedClass(Asset.class);

            // SessionFactory create hogi
            sessionFactory = configuration.buildSessionFactory();

        } catch (Exception e) {

            System.out.println("Hibernate Configuration Error");
            e.printStackTrace();
        }
    }

    // SessionFactory access karne ke liye method
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}