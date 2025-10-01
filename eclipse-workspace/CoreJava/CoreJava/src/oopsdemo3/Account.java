package oopsdemo3;

public class Account {

	private String name;
    protected double balance;
    

    //Using constructors to assign/initialize values for properties
    //Hence not using setter() methods
	public Account(String name, double balance) {
		
		this.name = name;
		this.balance = balance;
	}


	public String getName() {
		return name;
	}


	public double getBalance() {
		return balance;
	}
	  //final methods cannot be overridden
    final void deposit(double amt){
        balance+=amt;
        System.out.println("Depositing : "+amt);
    }
    public void withdraw(double amt){
        balance-=amt;
        System.out.println("Withdrawing :"+amt);
    }

    
}
