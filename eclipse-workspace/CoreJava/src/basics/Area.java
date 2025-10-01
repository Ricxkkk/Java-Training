package basics;

/**
 * This program calculates the area of a Circle.
 * It demonstrates the use of variables,arithmetic operations,
 * and console output in Java.
 * 
 * @version 1.0
 */
public class Area {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        double radius = 7.5; // Radius of circle
        double area; // variable to store the area
        final double PI =  3.14259; //constant value for pi
        
        //calculate the area of the circle
        area = PI * radius * radius;
        
        //Print the area to the console
        System.out.println("The area of the circle with radius " + radius + " is: " + area);
	}

}
