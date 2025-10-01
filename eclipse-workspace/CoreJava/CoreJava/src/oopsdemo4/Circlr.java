package oopsdemo4;

public class Circlr implements Shape {

	private double radius;
//Generate constructor using fields
	public Circlr(double radius) {
			this.radius = radius;
	
	}

	@Override
	public void draw() {
		// TODO Auto-generated method stub
		System.out.println("Drawing Circlr");
	}

	@Override
	public double getArea() {
		// TODO Auto-generated method stub
		return Math.PI*this.radius*this.radius;
	}
//generate getter() for radius
	public double getRadius() {
		return radius;
	}
	
	
	
}
