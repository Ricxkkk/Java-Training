package oopsdemo3;

/*
 * Program to demonstrate Method Overloading. - Static Polymorphism
 *
 * Overload add() method with different type/no. of Arguments
 */

class Addition
{
	public void add() 
	{
		System.out.println("Method OverLoading demo");
	}
	public void add(int a ,int b)
	{
		System.out.println("The Addition of 2 NOs is: "+(a+b));
	}
	public void add(double a,double b)
	{
		System.out.println("The Addition of 2 float Nos is: "+(a+b));
	}
	public void add(int a ,int b,int c)
	{
		System.out.println("The Addition of 3 NOs is: "+(a+b+c));
	}

	public void add(String s1 ,String s2 )
	{
		System.out.println("The Addition of 2 Strings is: "+(s1+s2));
	}
	
}
public class OverloadDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	Addition a1=new Addition();
	
	//invoke overload add() method
	a1.add();
	a1.add(20,30.5f);
	a1.add(34.55f,530.50f); //Type promotion-float ->double
	a1.add(100,300,600);
	a1.add("Java", "Programming");

	}

}
