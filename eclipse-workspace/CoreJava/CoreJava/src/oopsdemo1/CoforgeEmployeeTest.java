package oopsdemo1;

public class CoforgeEmployeeTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    //create objects e1,e2,e3 of employee class
		Employee developer = new Employee();
		Employee tester = new Employee();
		Employee sales = new Employee();
		
		System.out.println("************** Coforge Technologies ****************");
		
		//invoke Methods(method call)
		developer.inputEmployeeDetails(); //p1.eat();
		developer.calculateNetSalary();
		developer.displayEmployeeDetails();
        
        tester.inputEmployeeDetails();
        tester.calculateNetSalary();
        tester.displayEmployeeDetails();
	
        sales.inputEmployeeDetails();
        sales.calculateNetSalary();
        sales.displayEmployeeDetails();
		
	}

}
