package oopsdemo3;
/*
 * Method Overriding examples
 */
public class Trading {
	protected double tradeAmount;

	public Trading(double tradeAmount) {
	  super();
		this.tradeAmount = tradeAmount;
	}
	// Method to be overridden
    public void tradeDetails() {
        System.out.println("General Trading: Amount invested = " + tradeAmount);
    }

    // Profit/Loss calculation (default)
    public double calculateProfitLoss() {
        return 0; // No calculation for general trading
    }
}


/*
 * 
 * INheritance
*   protected -> within the sub class & class
*   
*   private ->only within the class
*   
*   public -> whithin the package
*   
*   default -> Inside the package
*   
*   
*   These 4 types of access modifiers
 *
 */
