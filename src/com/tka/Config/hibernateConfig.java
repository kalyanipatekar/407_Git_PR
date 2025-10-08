package com.tka.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.tka.entity.Employee;
import com.tka.entity.Address;

public class hibernateConfig {

    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                Configuration cfg = new Configuration().configure(); // reads hibernate.cfg.xml
                cfg.addAnnotatedClass(Employee.class);
                cfg.addAnnotatedClass(Address.class);
                sessionFactory = cfg.buildSessionFactory();
            } catch (Throwable e) {
                System.err.println("SessionFactory build failed: " + e);
                e.printStackTrace();
            }
        }
        return sessionFactory;
    }
}
