package mapsdemo;

import java.util.ArrayList;
import java.util.Collections;

/*
 * Comparator interface is used to order the objects of user-defined classes.
 * It sorts based multiple attributes of the class.
 */
public class ComparatorDemo {

	public static void main(String[] args) {
		

		ArrayList<Developer> a1 = new ArrayList<Developer>();
		
		Developer d1= new Developer(103, "Mike", "Java");
		Developer d2= new Developer(105, "Mary", "DotNet");
		Developer d3=new Developer(101,"Ravi","Angular");
		Developer d4=new Developer(102,"Hary","Php");
		Developer d5=new Developer(104,"Navin","Oracle");
		Developer d6=new Developer(105,"Jack","C#");
		Developer d7=new Developer(106,"Jim","C++");
		
		//adding developers to ArrayList
		
		al.add(d1);al.add(d2);al.add(d3);al.add(d4);al.add(d5);
		
		System.out.println("-------- UnSorted-----------");
		for(Developer i:al)
		{
			System.out.println(i.getId()+" "+i.getName()+" "+i.getDomain());
		}
		
		// sort by Id
		Collections.sort(al, new IdComparator()); // invoke compare method of IdComparator
	
		System.out.println("-------- Sort By Id-----------");
		for(Developer i:al)
		{
			System.out.println(i.getId()+" "+i.getName()+" "+i.getDomain());
		}
		
		//sort by Domain of developer
		Collections.sort(al,new DomainComparator());
		
		System.out.println("-------- Sort By Domain-----------");
		for(Developer i:al)
		{
			

		}
	}
}
