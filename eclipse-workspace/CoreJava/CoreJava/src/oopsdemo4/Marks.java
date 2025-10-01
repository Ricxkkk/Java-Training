package oopsdemo4;

public class Marks extends Trainee{
private double marks;

public Marks(String name, String address, int number, double marks) {
    super(name, address, number);
	this.marks = marks;
}

public double calculateMarks() {
	// TODO Auto-generated method stub
	
	System.out.println("Calculate Marks :");
	return (marks*2);
}


}
