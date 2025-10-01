package java8features;

public class Car implements Vehicle{
	
	private String brand;
	
	Car(String brand)
	{
		this.brand = brand;
	}

	public String getBrand() {
		return brand;
	}
	

	public String speedUp() {
		return "Car is Speeding Up !!!";
	}

	
	public String slowDown() {
		return "Car is Slowing Down !!!";
	}
}
