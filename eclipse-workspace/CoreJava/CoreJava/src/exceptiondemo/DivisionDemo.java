package exceptiondemo;

import java.util.Scanner;

public class DivisionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


int a, b, result;
        Scanner input = new Scanner(System.in);

        System.out.println("Input two integers :");
        a = input.nextInt();
        b = input.nextInt();
        
        try {
        	 result = a / b;
             System.out.println("Result = " + result);
        } 
 
        catch (ArithmeticException ex) {
		  //System.err.println("Exception caught: Division by zero."+e);
        	System.out.println("Divide by Zero Error. Please enter second number as NON-ZERO");
            ex.printStackTrace(); //Name,Description, StackTrace
            System.out.println("Exception Description :"+ex.getMessage());
            System.out.println("Exception Name & Description :"+ex.toString());
        
        
        }
        
        finally {   //cleanup operations
        	input.close();
        	System.out.println("In Finally Block");
		}
        
        
	}

}
