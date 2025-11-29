package flightbook;

import java.util.ArrayList;
import java.util.Scanner;

public class FlightBookingApp {

	static Scanner sc = new Scanner(System.in);
	static int PassengerIdcounter=0;
	public static void main(String[] args) {
		Admin admin = new Admin("Poorna");
		
		ArrayList<Passenger> passengers = new ArrayList<>();
		ArrayList<Flight> flights = new ArrayList<>();
		ArrayList<Booking> bookings = new ArrayList<>();
		
		flights.add(new Flight("AI101","Chennai","Mumbai",6000));
		flights.add(new Flight("KF802","Delhi","Russia",15000));
		flights.add(new Flight("AI202","Virudhunagar","Paris",20000));
		
		
		
		while(true)
		{
			admin.showMenu();
			System.out.println("Enter Your choice...");
			int choice = sc.nextInt();
			sc.nextLine();
			switch(choice)
			{
			case 1:
				registerPassenger(passengers);
				System.out.println("Passenger Registered.!");
				break;
				
			case 2:
				viewFlights(flights);
				break;
				
			case 3:
				if(passengers.isEmpty()) {
					System.out.println("No Passengers registered yet....");
					System.out.println("Please register passengers");
					break;
				}
				
				bookFlight(passengers,flights,bookings);
				System.out.println("You booking is Succesfully regitered");
				break;
				
			case 5:
				if(!searchFlight(flights)) {
					System.out.println("Sorry no Flights are found..!!");
				}
				break;
				
			case 4:
				if(bookings.isEmpty()) {
					System.out.println("No Booking are registered");
					break;
				}
				for(Booking b :bookings) {
					b.displayDetails();
				}
				break;
				
			case 6:
				System.out.println("Exiting...");
				return;
				
			default:
					System.out.println("Sorry..Enter the correct choice");
			
			}
		}

	}

	private static boolean searchFlight(ArrayList<Flight> flights) {
		
		System.out.println("Enter Form location");
		String src = sc.nextLine().toLowerCase();
		System.out.println("Enter to location");
		String des = sc.nextLine().toLowerCase();
		
		boolean found = false;
		System.out.println("The Flights are ");
		for(int i=0;i<flights.size();i++) {
			Flight f  = flights.get(i);
			if(f.getsource().toLowerCase().equals(src) && f.getdestination().toLowerCase().equals(des)) {
				System.out.println((i+1)+". "+f.getsource()+" to "+f.getdestination());
				found=true;
			}
		}
		return found;
		
		
	}

	private static void bookFlight(ArrayList<Passenger> passengers, ArrayList<Flight> flights, ArrayList<Booking> bookings) {
		System.out.println("Passenges List");
		for(Passenger p:passengers) {
			System.out.println(p.getPId()+". "+p.getName()+" phone: "+p.getContact() );
		}
		
		System.out.println("Select The passenger for booking");
		int pid = sc.nextInt();
		sc.nextLine();
		
		Passenger selectedPassenger = null;
		for(Passenger p: passengers) {
			if(p.getPId()==pid)
			{
				selectedPassenger = p;
				break;
			}
		}
		
		if(selectedPassenger==null) {
			System.out.println("Invalid PId");
			return;
		}
		
		if(!searchFlight(flights)) {
			System.out.println("Sorry..No flights are found");
			return;
		}
		System.out.println("Select the flight id");
		int fid  = sc.nextInt();
		sc.nextLine();
		
		if(fid<=0 || fid>flights.size()) {
			System.out.println("Please Enter the correct id !!...");
			return;
		}
		System.out.println("Enter the date to travel (dd/mm/YYYY)");
		String date = sc.nextLine();
		bookings.add(new Booking(selectedPassenger, flights.get(fid-1), date));
	}

	private static void viewFlights(ArrayList<Flight> flights) {
		System.out.println("Available flights are..");
		for(Flight flight : flights) {
			System.out.println(flight.getflightNo()+" : "+flight.getdestination()+" -> "+flight.getsource()+" Price - Rs."+flight.getprice());
		}
		
	}

	private static void registerPassenger(ArrayList<Passenger> passengers) {
		System.out.println("Enter Your name: ");
		String name = sc.nextLine();
		System.out.println("Enter your cantact : ");
		String contact = sc.nextLine();
		
		passengers.add(new Passenger(name,contact,++PassengerIdcounter));
		
	}

}
