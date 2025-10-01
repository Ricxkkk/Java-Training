package oopsdemo2;

/* 
 * Program to demonstate Multilevel Inheritance
 */
public class Staff {
	
	private int staffId;
    private String name;
    protected float basic,hra;  //protected variables can be accessed in Child class
	
    
    public Staff(int staffId, String name, float salary) {
		this.staffId = staffId;
		this.name = name;
		this.basic = salary;
		
	}
	void getHRA() {
        hra=(basic*60)/100;
        System.out.println("HRA :"+hra);
    }
    void display() {
        System.out.println(staffId+" "+name+" "+basic);
    }
    void printSal() {
        System.out.println("Total Salary : "+(basic+hra));
    }
    
}



