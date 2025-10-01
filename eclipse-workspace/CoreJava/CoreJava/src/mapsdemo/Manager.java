package mapsdemo;

import java.util.Objects;

public class Manager {
	// Manager class to represent a manager in the organization.
	// He can have multiple employees assigned to him.

	private int id;
	private String name;
	
	public Manager(int id, String name) {
		this.id = id;
		this.name = name;
	}

	   public void display() {
	        System.out.printf("👨‍💼 Manager ID: %d | Name: %s%n", id, name);
	    }

	   //Override equals & hashCode so HAshMAp can Identify managers umiquely
	   @Override
	   public int hashCode() {
		return Objects.hash(id, name);
	   }

	   @Override
	   public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Manager other = (Manager) obj;
		return id == other.id && Objects.equals(name, other.name);
	   }
	   
	
}
