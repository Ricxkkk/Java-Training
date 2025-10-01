package oopsdemo1;
//define attributes , methods & objects in  a Single Main Class  -> 3rd way of implementation in OOPS
public class Bicycle {
	
	int gear;
	void applyBrake()
	{
		System.out.println("Applying Brakes.... ");
	}

	public void startCycling()
	{
		gear+=1;
		System.out.println("Cycling in Gear No :"+gear);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Bicycle sportsBicycle = new Bicycle();
      
      sportsBicycle.startCycling();
      sportsBicycle.startCycling();
      sportsBicycle.startCycling();
      
      sportsBicycle.applyBrake();
      
	}

}
