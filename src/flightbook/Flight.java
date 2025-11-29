package flightbook;

public class Flight {
	private String flightNo;
	private String source;
	private String destination;
	private double price;
	
	Flight(String flightNo,String source,String destination,double price){
		this.flightNo = flightNo;
		this.source = source;
		this.destination = destination;
		this.price = price;
	}
	
	public String getflightNo() {
		return flightNo;
	}
	
	public String getsource() {
		return source;
	}
	
	public String getdestination() {
		return destination;
	}
	
	public double getprice() {
		return price;
	}
	
	public void setprice (double amt) {
		this.price = amt;
	}
}
