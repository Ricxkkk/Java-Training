package collectiondemo.banking;

public class BankingGenericsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		BankAccount<Integer> savingsAcc = new BankAccount<>("Alice", 123456);
		BankAccount<String> currentAcc = new BankAccount<>("Bob", "CURR-7890");
		BankAccount<Long> loanAcc = new BankAccount<>("Charlie", 8987994566L);
		
		 System.out.println("=== Account Details ===");
	        savingsAcc.displayAccountInfo();
	        currentAcc.displayAccountInfo();
	        loanAcc.displayAccountInfo();

	        System.out.println("\n=== Transactions ===");
	        // Using Generic Method for different transaction types
	        BankingUtil.printTransaction("Deposit of $5000"); 
	        BankingUtil.printTransaction(2500.75);  // double amount          (GENERIC METHOD  -> printTransaction)
	        BankingUtil.printTransaction(12345);    // transaction ID
	}

}
