package oopsdemo3;

/*
 * Overriding is a feature that allows a subclass or
 * child class to provide a specific implementation of a method
 * that is already provided by one of its super-classes or parent classes.
 */

class Bank
{
	private String name;

	Bank(String name) {
		this.name = name;
	}

	  int getRateOfInterest(){
	        return 0;
	    }
	    void display(){
	        System.out.println("Welcome to "+name+" Bank");
	    }
	
}

class SBI extends Bank{
	
	SBI(String name){
		super(name);
	}

	@Override
	int getRateOfInterest() {
		// TODO Auto-generated method stub
		return 5;
	}
	
}

class ICICI extends Bank{

	ICICI(String name) {
		super(name);
	}

	@Override
	int getRateOfInterest() {
		// TODO Auto-generated method stub
		return 7;
	}
	
}

class Axis extends Bank{

	 Axis(String name) {
		super(name);
	}

	 @Override
	 int getRateOfInterest() {             // Method Overridden in child class
		// TODO Auto-generated method stub
		return 6;
	 }
	
}
public class OverrideDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		SBI sbiBank = new SBI("SBI");
		ICICI iciciBank = new ICICI("ICICI");
		Axis axisBank = new Axis("Axis");
		
		sbiBank.display();
		System.out.println("The Interest Rate of SBI is : "+sbiBank.getRateOfInterest());   //invoke overridden
		
		iciciBank.display();
		System.out.println("The Interest Rate of ICICI is : "+iciciBank.getRateOfInterest());
		
		axisBank.display();
		System.out.println("The Interest Rate of Axis is : "+axisBank.getRateOfInterest());
	}

}
