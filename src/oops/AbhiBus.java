package oops;

public class AbhiBus implements PhonePe  {
	
	public void ticketBooking() {
		String From="hyd";
		String to="sap";
		String passangerName="Gopikrishna";
		int age=25;
		String mail="chamarthi07@gamail.com";
		
		System.out.println("from:"+ From);
		System.out.println("to:"+to);
		System.out.println("passangerName:"+ passangerName);
		System.out.println("age:"+age);
		System.out.println("mail:"+mail);
		System.out.println("price:"+price);
	}
	public static void main(String[] args) {
		AbhiBus ab=new AbhiBus();
		ab.ticketBooking();

	}

}
