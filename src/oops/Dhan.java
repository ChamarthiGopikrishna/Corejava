package oops;

public class Dhan extends NSE{
	public void brokeragecharges() {
		System.out.println("Dhan Brokerage charges are 30/-");
	}
 public static void main(String[] args) {
	Dhan d1=new Dhan();
	d1.stockInform();
	d1.ipo();
	d1.holidays();
	d1.brokeragecharges();
}
}
