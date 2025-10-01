package oopsdemo4;
//Abstract class representing a general Hospital Staff member
public abstract class HsopitalStaff {

	private String name;
    private String id;
    private String department;
	public HsopitalStaff(String name, String id, String department) {
		this.name = name;
		this.id = id;
		this.department = department;
	}
	  // Abstract method - must be implemented by subclasses
    public abstract void performDuties();

    // Concrete method - shared by all subclasses
    public void attendMeeting() {
        System.out.println(name + " is attending a hospital meeting.");
    }
	public String getName() {
		return name;
	}
	public String getId() {
		return id;
	}
	public String getDepartment() {
		return department;
	}
    
    
    
}
