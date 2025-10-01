package oopsdemo2;

//Single Inheritance Example



public class Employee {
	private int empId;
	private String name;
	
	//generate constructors using fields
	public Employee(int empId, String name) {
		super();
		this.empId = empId;
		this.name = name;
	}

	 void display()
		{
			System.out.println("********** Employee Details ***************");
			System.out.println("Employee Id :"+empId);
			System.out.println("Employee Name: "+name);
		}
	
	
}
