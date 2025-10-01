package oopsdemo2;

//Student has an Address
public class Student 
{
  
	int rollNo;
	String name;
	
	Address ad;// Entity Refernce -Aggregation - HAS A relationship

	public Student(int rollNo, String name, Address ad) {
		
		this.rollNo = rollNo;
		this.name = name;
		this.ad = ad;
	}
	
	 void display()
		{
			System.out.println("---------- Student Details ------------");
			System.out.println("Student Id   :"+rollNo );
			System.out.println("Student Name :"+name);
			
			System.out.println("Address: "+ad.city+" "+ad.state+" "+ad.country+" "+
			ad.pincode);
		}
	
}
