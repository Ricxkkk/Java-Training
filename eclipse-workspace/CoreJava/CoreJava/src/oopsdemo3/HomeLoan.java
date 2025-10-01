package oopsdemo3;

public class HomeLoan {

	private String customerName;
	private double loanAmount;
	private final double PROCESSING_FEE;   //final variable (unique per customer, must be initialized)
	public HomeLoan(String cutsomerName, double loanAmount, double pROCESSING_FEE) {
	    this.customerName = cutsomerName;
		this.loanAmount = loanAmount;
		PROCESSING_FEE = pROCESSING_FEE;
	}
	
	 public void showLoanDetails() {
	        System.out.println("Customer: " + customerName);
	        System.out.println("Loan Amount: " + loanAmount);
	        System.out.println("Processing Fee: " + PROCESSING_FEE);
	    }
}