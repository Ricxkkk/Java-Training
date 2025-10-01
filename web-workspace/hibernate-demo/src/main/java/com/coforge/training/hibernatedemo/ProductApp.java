package com.coforge.training.hibernatedemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.coforge.training.hibernatedemo.model.Product;

/**
*Author   :Rishabh.Porwal
*Date     :Sep 24, 2025
*Time     :11:57:42 AM
*Project  :hibernate-demo
*
*Hibernate is an Object-Relational Mapping (ORM) framework for Java that simplifies the development of database applications by allowing developers to work with Java objects instead of SQL queries. It provides a way to map Java classes to database tables and Java data types to SQL data types.
 * Hibernate handles the conversion between Java objects and database records, allowing developers to focus on their application logic rather than database interactions.
 * Hibernate provides features such as lazy loading, caching, and transaction management, which can improve application performance and scalability.
 * Hibernate supports various database systems and can be integrated with other Java frameworks such as Spring and Java EE.
 * Overall, Hibernate is a powerful tool for Java developers who want to simplify database interactions and improve application performance.
 * 
 * Hibernate Program to save a Product object to the database using XML configuration.
*/

public class ProductApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Configuration cfg=new Configuration();
        cfg.configure("hibernate.cfg.xml");
        
        SessionFactory sf=cfg.buildSessionFactory();
        Session session =sf.openSession();
        
        Transaction t=session.beginTransaction();
        
        Product p1 = new Product();
        
          //setting values to Product object using setter methods
          p1.setName("iPhone 17 pro max");
          p1.setDescription("Phone by Apple");
          p1.setPrice(140000.00f);
          session.save(p1);    //Object is in persistent state
          
        t.commit();
        
        System.out.println("Data Successfully Saved to Database");
        session.close();
        sf.close();
	}

}
