package flightbook;

public class Booking {
	private Passenger passenger;
	private Flight flight;
	private String date;
	
	Booking(Passenger passenger,Flight flight,String date){
		this.passenger = passenger;
		this.flight = flight;
		this.date = date;
	}
	
	public void displayDetails() {
		System.out.println("Hi "+passenger.getName()+" Phone: "+passenger.getContact());
		System.out.println(" Flight No :"+flight.getflightNo()+" "+flight.getsource()+" -> "+flight.getdestination());
		System.out.println("Traveldate : "+date);
		System.out.println("Your total Price is: "+flight.getprice());
		System.out.println("---------------------------------------------------------------------------------------");
	}
}
