package com.tka.Entity;

import com.tka.Config.hibernateConfig;

public class kalyani {
public static void main(String[]args) {
	SessionFactory sf=hibernateConfig.getSessionFactory();
	Session session =sf.openSession();
	Employee employee=new Employee("AA",25);
	Transaction tr=session.beginTransaction();
	session.save(employee);
	tr.commit();
}
}
