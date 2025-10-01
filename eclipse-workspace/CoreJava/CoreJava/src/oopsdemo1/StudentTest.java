package oopsdemo1;

public class StudentTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     
		
		//Create a object of Student class
		Student s1 = new Student();
		Student s2 = new Student();
		
		//invoke methods of students class using dot operator
       
		s1.input();
		float tot=s1.calculate();  //invokes method & returns value
		s1.display();
		System.out.println("Total Displayed from main:"+tot);
		
		//invoke methods of students class using dot operator
		s2.input();
		float tot1=s2.calculate();  //invokes method & returns value
		s2.display();
		System.out.println("Total Displayed from main:"+tot1);
	}

}
