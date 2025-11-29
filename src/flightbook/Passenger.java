package flightbook;

public class Passenger {
	private int PassengerId;
	private String name;
	private String contact;
	
	Passenger(String name,String contact,int PassengerId){
		this.name = name;
		this.contact = contact;
		this.PassengerId = PassengerId;
	}
	
	
	
	public String getName() {
		return name;
	}
	
	public String getContact() {
		return contact;
	}
	
	public int getPId() {
		return PassengerId;
	}
	
	
}
