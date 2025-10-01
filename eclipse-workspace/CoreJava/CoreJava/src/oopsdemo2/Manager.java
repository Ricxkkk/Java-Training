package oopsdemo2;

public class Manager extends Staff
{
	 protected float da;
	    private float gross;
	    
		public Manager(int staffId, String name, float salary) {
			super(staffId, name, salary);
			//this.da = da;
			//this.gross = gross;
		}
		 void getDA() {
		        da=(basic*60)/100;
		        System.out.println("Dearness Allowance : "+da);
		    }
		    void print() {
		        gross=basic+hra+da;
		        System.out.println("Total Salary of Manager : "+gross);
		    }
	    
}

//Staff -> Manager -> Director -Multilevel Inheritance

class Director extends Manager
{
	private float ta,gross;

	
		
	
	public Director(int staffId, String name, float salary, float gross, float ta) {
		super(staffId, name, salary);
		
	}
	void getTA() {
        ta=(basic*30)/100;
        System.out.println("Travelling Allowance : "+ta);
    }
    void print() {
        gross=basic+hra+da+ta;
        System.out.println("Total Salary of Director : "+gross);
    }
}