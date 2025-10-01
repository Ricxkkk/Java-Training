package oopsdemo2;

public class SingleInheritanceDemo {
	
	public static void main(String[] args) {

	Developer d1= new Developer(101,"James Gosling","JDBC","Santender Bank");
	Developer d2 = new Developer(105,"Rod Jhonson","Spring Framewrok","Virgin Atlantic");
	
	d1.display();
	d1.displayDeveloperDetails();
	
	d2.display();
	d2.displayDeveloperDetails();
	
	Employee e1 = new Employee(106,"Mike");
	e1.display();
	
	}
}
