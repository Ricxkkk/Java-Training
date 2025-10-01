package mapsdemo;

import java.util.Comparator;

public class DomainComparator implements Comparator<Developer>{

	@Override
	public int compare(Developer o1, Developer o2) {
		Developer d1 =(Developer) o1;
		Developer d2= (Developer) o2;
		
		return d1.domain.compareTo(d2.domain);
	}

	
}
