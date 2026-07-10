package oops;

public interface PhonePe {
// we can only abstract methods..
	
	public PhonePe() {
		// we can't create constructor for interface
		
	}
	
	
	{
		// we can't create instance blocks
	}
	
	ststic{
		// we can't crate static blocks
	}
	
	public static final int price=1000;  // by defualt interface variables are public static final 
	// in interface by deafualt methods are public and abstract
	public void ticketBooking(); // declaration--abstract-method
	
	
	public static void main(String[] args) {
		PhonePe ph=new PhonePe();// we can't crate abject for interface
	}
}
