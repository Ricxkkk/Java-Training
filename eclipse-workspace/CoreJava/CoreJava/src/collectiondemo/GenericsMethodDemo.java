package collectiondemo;

public class GenericsMethodDemo {

	//generic method to print array of different types
	public static <E> void printArray(E[] inputArray) 
	{
		for(E element:inputArray)                     // FOR EACH LOOP
		{ 
			System.out.println(element);  
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
          
		//create arrays of Integer,Double and Character
		  Integer[] intArray = { 1, 2, 3, 4, 5 };
	      Double[] doubleArray = { 1.1, 2.2, 3.3, 4.4 };
	      Character[] charArray = { 'H', 'E', 'L', 'L', 'O' };

	      System.out.println("Array integerArray contains:");
	      printArray(intArray);   // pass an Integer array

	      System.out.println("\nArray doubleArray contains:");
	      printArray(doubleArray);   // pass a Double array

	      System.out.println("\nArray characterArray contains:");
	      printArray(charArray);   // pass a Character array
	}

}
