package collectiondemo.listdemo;

import java.util.ArrayList;

public class ArrayListDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Create a Generic ArrayList of type String
		ArrayList<String> p1 = new ArrayList<>();
		
		//add elements to Arraylist
		p1.add("Java");
		p1.add("Per1");
		p1.add("C++");
		p1.add("C# 5.0");
		p1.add("Java");      //Stores duplicate elements
		p1.add("Python");
		
		//display Arraylist contents as list
		
		System.out.println("Programming Languages ArrayList :"+p1);
		
		//Access elements using get() method
		System.out.println("Element at Index 1 is : "+p1.get(1));
		System.out.println("Does Arryalist Contains element java ? :"+p1.contains("java"));
		
		//Add elements at specific index
		p1.add(2,"Oracle");
		System.out.println("Programming Languages ArrayList :"+p1);
		
		//manipulations
		System.out.println("Is ArrayList Empty ? :"+p1.isEmpty());
		System.out.println("The position of Python :"+p1.indexOf("Python"));
		System.out.println("The size of ArrayList is :"+p1.size());
		
		//Create a Arraylist to store Marks
		ArrayList<Integer> marks = new ArrayList<>();
		marks.add(89);
		marks.add(45);
		marks.add(68);
		marks.add(94);
		marks.add(75);
		marks.add(89);
	}

}
