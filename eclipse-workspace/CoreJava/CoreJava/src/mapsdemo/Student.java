package mapsdemo;


//Java Comparable interface is used to order the objects of user-defined class.
public class Student implements Comparable<Student> {

	private int rollno;
	 private String name;
	 private int age;
	
	public Student(int rollno, String name, int age) {
		this.setRollno(rollno);
		this.setName(name);
		this.setAge(age);
	}

	@Override
//	public int compareTo(Student st) {
//		// TODO Auto-generated method stub
//		return 0;
//	}
//	
	

public int compareTo(Student st) {
	if(getAge() == st.getAge())
		return 0;
	else if(getAge()>st.getAge())
		return 1;
	else
		return -1;
}

	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
}