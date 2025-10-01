package collectiondemo.banking;

public class BankAccount<T>{      //generic class for bank account
	
	private String accountHolder;
    private T accountNumber;  // Can be Integer, Long, String, etc.
	
    public BankAccount(String accountHolder, T accountNumber) {
		this.accountHolder = accountHolder;
		this.accountNumber = accountNumber;
	}

	public String getAccountHolder() {
		return accountHolder;
	}

	public T getAccountNumber() {
		return accountNumber;
	}


public void displayAccountInfo() {
		System.out.println("Account Holder: " + accountHolder);
		System.out.println("Account Number: " + accountNumber);
	}
}
