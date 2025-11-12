package flightbookingsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class bookingapp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Admin admin = new Admin("sujiii!!!");
		
		ArrayList<Passenger> passengers = new ArrayList<>();
		ArrayList<Flight> flights = new ArrayList<>();
		ArrayList<booking> bookings = new ArrayList<>();
	
		flights.add(new Flight("AIR INDIA 01", "TRICHY", "MUMBAI", 5000));
		flights.add(new Flight("EK 03", "COIMBATORE", "DUBAI", 7000));
		flights.add(new Flight("ING 09", "KERALA", "CHENNAI", 6000));
		flights.add(new Flight("AIR BUS 23", "WEST BENGAL", "KANYA KUMARI", 10000));
		
		int passengerIdCounter = 1;
		
		while(true) {
			admin.showMenu();
			System.out.println("give your choice:");
			int choice = sc.nextInt();
			sc.nextLine();
			
			switch(choice) {
			case 1:
				System.out.println("good name:");
				String pname = sc.nextLine();
				System.out.println("your contact:");
				String contact = sc.nextLine();
				
				passengers.add(new Passenger(passengerIdCounter++, pname, contact));
				System.out.println("Passenger Registered!");
				break;
			
			case 2:
				System.out.println("Your Flights:");
				for(Flight f: flights) {
					System.out.println(f.getf_No()
							+": "+f.getSource()
							+"-> "+f.getDestination()
							+":Rs."+f.getPrice());
				}
				break;
				
			case 3:
				if(passengers.isEmpty()) {
					System.out.println("Registerr a Passenger Frist...");
					break;
				}
					System.out.println("Passenger List:");
					for(Passenger p: passengers) {
						System.out.println(p.getId()+": "+
								p.getname());
					}
						System.out.println("Enter Passenger ID:");
						int pid = sc.nextInt();
						sc.nextLine();
						
						Passenger selectedPssenger = null;
						for(Passenger p: passengers) {
							if(p.getId()==pid) {
								selectedPssenger = p;
								break;
								
						}

					}
						if(selectedPssenger == null) {
							System.out.println("Invalid ID");
							break;
							}
						System.out.println("Flights:");
						for(int i=0; i<flights.size();i++) {
							System.out.println((i+1)+". "+flights.get(i).getf_No());
						}
						System.out.println("Choose Flight number:");
						int fid = sc.nextInt();
						sc.nextLine();
						
						System.out.println("Your travel date(dd-mm-yyyy):");
						String date = sc.nextLine();
						
						bookings.add(new booking(selectedPssenger, flights.get(fid-1), date));
						System.out.println("Flight Booked!!!");
						break;
				
			case 4:
				if(bookings.isEmpty()) {
					System.out.println("No Bookings yet");
					break;
				}
				for(booking b: bookings)
				{
					b.display();
				}
				break;
				
			case 5:
				System.out.println("Enter Source:");
				String src = sc.nextLine().toLowerCase();
				System.out.println("Enter Destination:");
				String dest = sc.nextLine().toLowerCase();
				
				boolean found = false;
				
				System.out.println("Search Results:");
				for(Flight f:flights) {
					if(f.getSource().toLowerCase().equals(src) && f.getDestination().toLowerCase().equals(dest)) {
						System.out.println(f.getf_No()
								+": "+f.getSource()+"-> "+
								f.getDestination()+" - "
								+f.getPrice());
		 				found = true;
					}
					
				}
				if( !found) {
					System.out.println("No flights found for the selected route");
				}
				break;
				
			case 6:
				System.out.println("goodbye!!");
				sc.close();
				System.exit(0);
				break;
			
			default:
				System.out.println("Try again plaease!!!");
				
			}
		}
	}
}


