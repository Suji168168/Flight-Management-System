package flightbookingsystem;

public class booking {
		private Passenger passenger;
		private Flight flight;
		private String date;
		
		public booking(Passenger passenger, Flight flight, String date) {
			this.passenger = passenger;
			this.flight = flight;
			this.date = date;
		}
		
		public void display() {
			System.out.println("Passenger: "+passenger.getname()+"("+passenger.getcontact()+")");
			System.out.println("Fight: "+flight.getf_No()+" - "+flight.getSource()+" to "+ flight.getDestination());
			System.out.println("Date:"+date+"Rs."+flight.getPrice());
			System.out.println("----------------------------------");
		}

	}

