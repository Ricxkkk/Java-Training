package oopsdemo1;

public class ConstructorDemo {
//	
//	Constructor is a special method with the same name of a class, 
//	 * which initializes an Object properties.
//	 * Same name as the class and no return type.
//	 * Special Method invoked whenever an instance/object of a given class is created.

	    int id;
		String name;
		float salary;
	
		public ConstructorDemo() {
		System.out.println("Iam Implicit Constructor");
		id = 101;
		name = "Mike";
		salary = 5000.00f;
			
			// TODO Auto-generated constructor stub
		}
  
		 // generate Constructor with arguments
		// Source Menu -> Generate Constructor using Fields
		// --> Select All --> Generate Button
		
		public ConstructorDemo(int id, String name, float salary) {
			System.out.println("Iam Parameterized Constructor");
			this.id = id;
			this.name = name;
			this.salary = salary;
		}
		
		void display()
		{
			System.out.println(this.id+ " "+this.name+" "+this.salary);
		}
		
		public static void main(String[] args)
		{
			ConstructorDemo cd1=new ConstructorDemo(); //invoke implicit Constructor
			ConstructorDemo cd2=new ConstructorDemo(102, "John",6000.00f); //invoke parameterized constructor
			ConstructorDemo cd3=new ConstructorDemo(103, "Gavin",5000.00f);  //invoke parameterized constructor
			
			ConstructorDemo cd4=new ConstructorDemo();
			ConstructorDemo cd5=new ConstructorDemo();
		
	        cd1.display();
	        cd2.display();
	        cd3.display();
	        cd4.display();
	        cd5.display();
	        
		
		}

}
