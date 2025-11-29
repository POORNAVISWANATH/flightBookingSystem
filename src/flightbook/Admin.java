package flightbook;

public class Admin extends User{
	
	Admin(String name){
		super(name);
	}
	@Override
	public void showMenu() {
		System.out.println("Welcome "+name+" - FlightBooking System");
		System.out.println("Press '1' for Register Passenger");
		System.out.println("Press '2' View flights");	
		System.out.println("Press '3' Book flight");
		System.out.println("Press '4' View Bookings");
		System.out.println("Press '5' Search Flights");
		System.out.println("Press '6' for Exit");
	}
}
