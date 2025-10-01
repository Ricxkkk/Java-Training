package mapsdemo;

public class Developer {

	//define attributes
	int id;
	String name,domain;
	
	//generate constructors
	public Developer(int id, String name, String domain) {
		this.id = id;
		this.name = name;
		this.domain = domain;
	}
	
	//generate getter
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getDomain() {
		return domain;
	}
	
	
}
