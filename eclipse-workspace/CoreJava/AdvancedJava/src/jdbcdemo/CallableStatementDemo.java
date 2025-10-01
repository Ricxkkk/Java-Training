package jdbcdemo;

import java.util.Scanner;

public class CallableStatementDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			Skills s = new Skills();
	Scanner scan=new Scanner(System.in);
			
	        System.out.println("Enter Candidate Details to get Skills");
			System.out.println("Enter Candidate Id : ");
			int id=scan.nextInt();
			
			s.getSkils(id);
			scan.close();
			
		} catch (Exception e) {
			
			e.printStackTrace();
		
		}
	}

}
