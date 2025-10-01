package com.coforge.training.hibernatedemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.coforge.training.hibernatedemo.model.Student;

/**
*Author   :Rishabh.Porwal
*Date     :Sep 24, 2025
*Time     :12:34:46 PM
*Project  :hibernate-demo
*/

public class StudentApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Configuration cfg=new Configuration();
        cfg.configure("hibernate.cfg.xml");
        
        SessionFactory sf=cfg.buildSessionFactory();
        
        Session session =sf.openSession();
        
        Transaction t=session.beginTransaction();
        
        Student s1 = new Student();
        
        
        s1.setName("Ravy");
        s1.setBranch("Civil");
        s1.setMarks(75.00f);
        
        
      //persist() is a JPA method to save the entity , used for annotated classes
      //used within tranactional context
        session.persist(s1);    
        
        t.commit();
        System.out.println("Data Successfully Saved to Database");
        session.close();
        sf.close();
	}

}
