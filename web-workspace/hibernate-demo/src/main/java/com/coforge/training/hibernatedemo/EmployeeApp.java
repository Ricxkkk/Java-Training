package com.coforge.training.hibernatedemo;


import org.hibernate.Transaction;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


import com.coforge.training.hibernatedemo.model.Employee;

/**
 * Hibernate Demo Applictaion to save Employee Object using Hibernate ORM Tool
 *using XML Configuration
 */
public class EmployeeApp 
{
    public static void main( String[] args )
    {
    	//COnfigure hibernate App
    	Configuration cfg=new Configuration().configure("hibernate.cfg.xml");
        System.out.println( "Configuration Object Created" );
        
        //It is a factory of sessions
        SessionFactory factory = cfg.buildSessionFactory();
        System.out.println("SessionFactory Object Created");
        
        //Create physical connection with db
        Session session = factory.openSession();
        System.out.println("Session Object Created");
        
        //Create Transaction Object to handle transactions
        Transaction tx=session.beginTransaction();
        System.out.println("Transaction Object Created");
        
        //Create Employee Object
        Employee emp = new Employee(104,"Rohan","David",90000,"IT","rhxn@hibernate.org");
        
        
            // persist() is a JPA method to save the entity , used for annotated classes
     		// it returns the generated identifier
     		//used within Transactional context                                                                                                                                                                                                                                                                                                                                                                                                                                                          
            session.save(emp);  //Save Employee Object to DB
        
        tx.commit(); 
        System.out.println("Data Successfully Saved to Database");
        session.close();
        factory.close();
    }
}
