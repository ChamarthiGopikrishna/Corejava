package loops;

public class Discount1 {
	public void shopping() {
		int bill=5000;
		int total;
		int finalBill;
		
		if(bill>1000) {
			System.out.println("no discount");
		}else if(bill<1000 && bill>=5000) {
			int percentage=10;
			int total1=(bill*percentage)/100;
			int finalBil1l=bill-total1;
			System.out.println("Final Bill u have 10% diss"+finalBil1l);
		}
	}
public static void main(String[] args) {
	Discount1 d= new Discount1();
	d.shopping();
}
}
