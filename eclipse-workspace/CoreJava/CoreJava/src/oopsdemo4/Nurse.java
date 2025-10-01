package oopsdemo4;

public class Nurse extends HsopitalStaff{
	private int patientLoad;

	public Nurse(String name, String id, String department, int patientLoad) {
		super(name, id, department);
		this.patientLoad = patientLoad;
	}

	@Override
	public void performDuties() {
		// TODO Auto-generated method stub
		
		
		System.out.println(getName() + " is caring for " + patientLoad + 
	            " patients in the " + getDepartment() + " department.");
	}            
	            
	            
	public void administerMedication() {
	   System.out.println(getName() + " is administering medication to patients.");
	}
	}

	

	
	

	
	
	