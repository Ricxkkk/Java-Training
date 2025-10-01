package basics;
import java.util.*;
/**
* Author :Rishabh.Porwal
* Date   :Sep 1, 2025
* Time   :11:52:48 AM
* Project:CoreJava
*/
// Program to Check whether entered character is alphabet or not using Ternary Operator
public class TernaryDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      char myChar;
      Scanner sc = new Scanner(System.in);
      
      System.out.println("Enter a Character :");
      myChar = sc.next().charAt(0);  //Take single charcter input
      
      //Ternary operator
      
      String output = (myChar >= 'a' && myChar <= 'z') || (myChar >= 'A' && myChar <= 'Z') ?
    		  myChar+" is an Alphabet" :myChar+" is not an Alphabet";
      System.out.println(output);
	}

}
