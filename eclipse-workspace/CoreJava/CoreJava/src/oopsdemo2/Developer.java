package oopsdemo2;
//child class - Inheritance -is a relationship


public class Developer extends Employee
{
 public Developer(int empId, String name) {
		super(empId, name);
		// TODO Auto-generated constructor stub
	}
 private String skillSet;
 private String projectName;
 
 
 public Developer(int empId, String name, String skillSet, String projectName) {
	super(empId, name);
	this.skillSet = skillSet;
	this.projectName = projectName;}
			
	
	//method to display developer details
	public void displayDeveloperDetails() {
		// call parent class method
		
		System.out.println("Skill Set: " + skillSet);
		System.out.println("Project Name: " + projectName);
	
 }
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
}
