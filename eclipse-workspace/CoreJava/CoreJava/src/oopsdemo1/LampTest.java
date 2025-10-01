package oopsdemo1;
//instance class
 class Lamp {

	boolean isOn;
	//method to turn ON the light
	void turnOn() {
		isOn = true;
		System.out.println("Light On? "+isOn);
	}
	
	//method to turn Off the light
	void turnOff()
	{
		isOn = false;
		System.out.println("Light On? "+isOn);
				
	}
}

public class LampTest{
	public static void main(String[] args) {
		
		//create lamp objects led & halogen
		Lamp led =new Lamp();
		Lamp halogen = new Lamp();
		
		//switch on led & halogen
		led.turnOff();
		halogen.turnOff();

	}
}
