package oopsdemo3;

public class CargoShipment {

	
	private String shipmentId;
    private String sender;
    private String receiver;
    private double weight;   // in kg
    private String destination;
    private String cargoType;
	public CargoShipment(String shipmentId, String destination) {
		super();
		this.shipmentId = shipmentId;
		this.destination = destination;
		this.weight =  0.0;
		this.cargoType = "General";
	}
	
	
	//Constructor 2 : Shipment with sender,receiver and weight
	public CargoShipment(String shipmentId, String sender, String receiver, double weight) {
		
		this.shipmentId = shipmentId;
		this.sender = sender;
		this.receiver = receiver;
		this.weight = weight;
		this.cargoType = "General";
	}
    
	//Constructor 3 : Shipment with all details
		public CargoShipment(String shipmentId, String sender, String receiver, double weight,String destination, String cargoType) {
			
			this.shipmentId = shipmentId;
			this.sender = sender;
			this.receiver = receiver;
			this.weight = weight;
			this.cargoType = cargoType;
			this.destination= destination;
		}
		// Method to display shipment details
	    public void showShipmentDetails() {
	        System.out.println("Shipment ID: " + shipmentId);
	        System.out.println("Sender: " + sender);
	        System.out.println("Receiver: " + receiver);
	        System.out.println("Weight: " + weight + " kg");
	        System.out.println("Destination: " + destination);
	        System.out.println("Cargo Type: " + cargoType);
	        System.out.println("-----------------------------------");
	    }
}
