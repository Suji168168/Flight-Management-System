package flightbookingsystem;

public class Admin extends User{
	public Admin(String name) {
		super(name);
	}
	
	public void showMenu() {
		System.out.println("Warm Welcome"+name+" - Flight Booking System!!");
		System.out.println("1. Register please!!"+name);
		System.out.println("2. Your Flight!!"+name);
		System.out.println("3. Booking is on!!"+name);
		System.out.println("4. Your Booking!!"+name);
		System.out.println("5. search your Flight!!"+name);
		System.out.println("6. bye bye!!"+name);
	}

}
