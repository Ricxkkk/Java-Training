package oopsdemo2;

public class SingleInheritanceAirline {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    AirlineBooking booking1 = new AirlineBooking("James Gosling", 32, "FG567766");
    
    booking1.bookTicket();
    booking1.displayBookingDetails();
    booking1.displayPassengerDetails();
    
    //Create booking (child class object)
    AirlineBooking booking2 = new AirlineBooking("Rod Johnson", 32, "ZWER34567");
    
    booking2.bookTicket();
    booking2.displayBookingDetails();
    booking2.displayPassengerDetails();
    
    
	}

}
