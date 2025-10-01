package arraysdemo;

import java.util.*;
import java.util.Iterator;
import java.util.Scanner;

//Program to enter elements in to array & display it
public class ArraysIO {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] marks = {78,56,23,44,90,98,67,55,35,84}; //declare & initialize array
		
		System.out.println("*************** Arrays of Marks ******************");
		for(int i =0; i<marks.length; i++) {
			System.out.println(marks[i]+"\t");
		}
		System.out.println();
		System.out.println("The Size of Array: "+marks.length);
		System.out.println("First Element of Array is: "+marks[0]);

		System.out.println("Last Element of Array is: "+marks[marks.length-1]);
		
		//Enter values to array at run time
		
		System.out.println("********************************************");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Total No. of Students: ");
		int n = sc.nextInt();
		
		int marks2[] = new int[n]; //declare  array & allocate memory of size n
		
		System.out.println("Enter Marks2 Array Elements : ");
		for(int i=0; i<n; i++) {
			marks2[i] = sc.nextInt();
			}
           System.out.println("************ Marks2 Array Contents ***************");
           for(int i=0; i<marks2.length; i++) {
        	   System.out.println(marks2[i]+" ");
           }
           System.out.println();
           System.out.println("Display Marks Array without Loop");
           System.out.println(Arrays.toString(marks));
           
           sc.close();
	}

}
