package oopsdemo4;

public class Rectangle implements Shape {

	private double width;

	private double height;


	//generate constructors using fields
	public Rectangle(double width, double height) {
		this.width = width;
		this.height = height;
	}


	@Override
	public void draw() {
		// TODO Auto-generated method stub
		System.out.println("Drawing Rectangle");
	}


	@Override
	public double getArea() {
		// TODO Auto-generated method stub
		return this.height*this.width;
	}
	
	
}
