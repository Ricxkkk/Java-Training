package exceptiondemo;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ShoppingInstallment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter Total Bill Amount");
            double billAmount = sc.nextDouble();

            System.out.println("Enter Number of Installments: ");
            int installments = sc.nextInt();
            // Validate installments
            // Risky operation: division
            double perInstallment = billAmount / installments;

            System.out.println("❌ Error: Installments amount ₹" + perInstallment);
        } 
        catch (ArithmeticException e) {
            // Handles divide by zero case
            System.out.println("❌ Error: Installments cannot be 0.");
        } 
        catch (InputMismatchException e) {
            // Handles wrong input type case
            System.out.println("❌ Error: Please enter only numeric values.");
        } 
        catch (Exception e) {
            // Handles any other unknown exception
            System.out.println("❌ Unexpected Error: " + e.getMessage());
        } 
        finally {
            System.out.println("🔒 Transaction process completed. Thank you for shopping!");
            sc.close();
        }
} 
}
