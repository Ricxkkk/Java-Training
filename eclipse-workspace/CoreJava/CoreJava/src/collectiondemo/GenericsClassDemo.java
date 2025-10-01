package collectiondemo;

public class GenericsClassDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Sample<String> s1 = new Sample<String>("Java Generics");  //Object of Generic class for Type String
		System.out.println("Display from Generic class by passing String Object :"+s1.getData());
		
		Sample<Integer> s2 = new Sample<Integer>(200);
		System.out.println("Display the Generic class by passing Integer Object :"+s2.getData());
		
		Sample<Double> s3 = new Sample<Double>(555.50);
		System.out.println("Display the Generic class by passing Double Object :"+s3.getData());
	}

}
