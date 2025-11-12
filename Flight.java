package flightbookingsystem;

public class Flight {
	private String f_No;
	private String source;
	private String destination;
	private double price;
	
	public Flight(String f_No, String source, String destiny, double price) {
		this.f_No = f_No;
		this.source = source;
		this.destination = destination;
		this.price = price;
	}
	
	public String getf_No() {
		return f_No;
	}
	public String getSource() {
		return source;
	}
	public double getPrice() {
		return price;
	}
	public String getDestination() {
		return destination;
	}

}
