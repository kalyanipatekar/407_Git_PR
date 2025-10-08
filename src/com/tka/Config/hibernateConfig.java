package com.tka.Config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.tka.entity.Course;
import com.tka.entity.Student;

public class hibernateConfig {

    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                Configuration cfg = new Configuration().configure(); // classpath मधल्या hibernate.cfg.xml वाचतो
                cfg.addAnnotatedClass(Course.class);
                cfg.addAnnotatedClass(Student.class);
                sessionFactory = cfg.buildSessionFactory();
            } catch (Throwable e) {
                System.err.println("SessionFactory build failed: " + e);
                e.printStackTrace();
            }
        }
        return sessionFactory;
    }
}
