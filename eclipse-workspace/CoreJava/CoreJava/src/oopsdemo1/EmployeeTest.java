package oopsdemo1;

public class EmployeeTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    //create objects e1,e2,e3 of employee class
		Employee e1 = new Employee();
		Employee e2 = new Employee();
		Employee e3 = new Employee();
		
		//invoke Methods(method call)
		e1.inputEmployeeDetails(); //p1.eat();
		e1.calculateNetSalary();
        e1.displayEmployeeDetails();
        
        e2.inputEmployeeDetails();
        e2.calculateNetSalary();
        e2.displayEmployeeDetails();
	
        e3.inputEmployeeDetails();
        e3.calculateNetSalary();
        e3.displayEmployeeDetails();
		
	}

}
