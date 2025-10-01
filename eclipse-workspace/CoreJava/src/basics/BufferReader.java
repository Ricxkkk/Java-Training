package basics;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * Author :Rishabh.Porwal
 * Date   :Aug 30, 2025
 * Time   :10:35:56 AM
 * Project:CoreJava
 */

public class BufferReader {
	public static void main(String[] args) throws Exception{
		InputStreamReader r = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(r);

		System.out.println("Enter your name");
		String name = br.readLine();
		System.out.println("Enter your Age");
		int age = Integer.parseInt(br.readLine());
		System.out.println("My Salary is");
		float salary = Float.parseFloat(br.readLine());

		System.out.println("Welcome "+name+",your Age is:"+age+" and yours salary is:"+salary);
	}

}
