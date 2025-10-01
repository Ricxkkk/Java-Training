package oopsdemo1;

public class TestTime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Time t1 = new Time(12,45,55);
      Time t2 = new Time(10,30,30);
      
      Time sum = t1.add(t2);
      
      System.out.println("Result of Addition: ");
      sum.display();
	}

}
