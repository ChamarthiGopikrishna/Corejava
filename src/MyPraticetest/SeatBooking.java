package MyPraticetest;

public class SeatBooking { 
	public void busticketbooking() {
		String seat="gold";
		
	if(seat.equals("gold")) {
			System.out.println("gold seat only for women");
	}else if (seat.equals("silver")) {
		System.out.println("Silver seat");	
		} else if(seat.equals("normal")) {
			System.out.println("normal seat");
		}
		
	}
public static void main(String[] args) {
	SeatBooking s=new SeatBooking();
	s.busticketbooking();
}
}
