package oopsdemo1;
import java.util.*;

//Program to demonstrate working of constructors

 class Person {  //Generate implicit constructor

	 private String name,consistuency;
	 private int age;
	 private Scanner s;
	 
	 public Person(){
	 
	 System.out.println("Voter Eligibility App");
		age=0;
		name="";
		consistuency="Bengaluru";
		s=new Scanner(System.in);
	 }

 
 public Person(String name, int age) { //parameterized constructor 2 args
	 this.name = name;
	 this.age =age;
	 this.consistuency = "Mumbai";
 }
 
 //parameterized constructor 3 args
 
 public Person(String name, String consistuency, int age) {
	 this.name = name;
	 this.age =age;
	 this.consistuency = consistuency;
 }

 void input()
	{
		System.out.println("Enter ur Name:");
		name=s.nextLine();
		System.out.println("Enter ur Age:");
		age=s.nextInt();
	}
	
	void print()
	{
		System.out.println("Name is :"+name);
		System.out.println("Age is :"+age);
		System.out.println("Constituency is :"+consistuency);
	}
 }
		