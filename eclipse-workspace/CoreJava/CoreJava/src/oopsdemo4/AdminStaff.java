package oopsdemo4;

public class AdminStaff extends HsopitalStaff{
	private String role;

	public AdminStaff(String name, String id, String department, String role) {
		super(name, id, department);
		this.role = role;
	}

	@Override
	public void performDuties() {
		// TODO Auto-generated method stub
		System.out.println(getName() + " is performing " + role + 
                " tasks in the " + getDepartment() + " department.");	
                
	}

	
	public void processPaperwork() {
        System.out.println(getName() + " is processing hospital paperwork.");
    }
	
	
}
