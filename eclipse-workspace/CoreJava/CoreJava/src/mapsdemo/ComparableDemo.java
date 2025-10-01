package mapsdemo;

import java.util.ArrayList;
import java.util.Collections;

public class ComparableDemo {

	public static void main(String[] args) {
	
		ArrayList<Student> al = new ArrayList<Student>();
		al.add(new Student(111,"John",29));
		al.add(new Student(222, "Mike", 21));
		al.add(new Student(555, "Mary", 26));
		al.add(new Student(444, "Rose", 20));
		al.add(new Student(666, "RIck", 65));
		
		System.out.println("*****************Students List******************");
		for(Student st:al) {
			System.out.println(st.getRollno()+" "+st.getName()+" "+st.getAge());
		}
		
		Collections.sort(al); //  invokes compareTo() method of Student class
		
		System.out.println("****************Students sorted list based on age**************");
		for(Student st:al) {
			System.out.println(st.getRollno()+" "+st.getName()+" "+st.getAge());
		}

		
	}

}
