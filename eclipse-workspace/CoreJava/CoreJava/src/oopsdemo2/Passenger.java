package oopsdemo2;


//* Single Inheritance example in Java for an Airline Booking System

public class Passenger {

	private String name;
    private int age;
    private String passportNumber;
    
    public Passenger(String name2, int age2, String passportNumber2) {
		// TODO Auto-generated constructor stub
	}
	 public void displayPassengerDetails() {
	        System.out.println("----- Passenger Details -----");
	        System.out.println("Name: " + name);
	        System.out.println("Age: " + age);
	        System.out.println("Passport Number: " + passportNumber);
	    }
    
}
