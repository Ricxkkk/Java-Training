package oopsdemo3;

public class CryptoTrading extends Trading{

	public CryptoTrading(double tradeAmount) {
		super(tradeAmount);
		
	}

	@Override
	public void tradeDetails() {
		System.out.println("Crypto Trading: Trading digital currencies like Bitcoin, Ethereum.");
        System.out.println("Amount invested = " + tradeAmount);
	}

	@Override
	public double calculateProfitLoss() {
		 // Assume 20% profit
        return tradeAmount * 0.20;
	}
	
	

}
