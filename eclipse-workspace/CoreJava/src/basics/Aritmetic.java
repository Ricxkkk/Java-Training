package basics;

import java.io.BufferedReader;
import java.io.InputStreamReader;


/**
* Author :Rishabh.Porwal
* Date   :Aug 30, 2025
* Time   :11:27:05 AM
* Project:CoreJava
*/

public class Aritmetic {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		//Declearation of variables
		int a,b,sum,sub,mul;
		float div;
		String name;
		
		//BufferedReader for input
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		//Input Statement - Take Input using BufferedReader
		System.out.println("Enter 2 Numbers :");
		a = Integer.parseInt(br.readLine());
		b = Integer.parseInt(br.readLine());
		
		System.out.println("Enter your Name : ");
		name = br.readLine();  // Accepts multiple words directly
		
		//Process
		
		sum = a + b;
		sub = a - b;
		mul = a * b;
		div = (float)a/b;
		
		//display output
		System.out.println("The sum is:"+sum);
		System.out.println("");
		System.out.println(" ");
		System.out.println("");
		
	}

}
