package loops;

public class Discount {
	public void discount() {
		int bill=1000;
		int discpercentage = 0;
				int discount=(bill*discpercentage)/100;
						System.out.println("no discount");
		{
			int Bill=5000;
			} if(bill>=1000 && bill<=5000) {
			int Discpercentage=10;
			int Discount=(bill*Discpercentage)/100;
			System.out.println("you have 10% discount");
			int amount=10000;
			int dispercentage=20;
			int discunt=(amount*discount)/100;
			System.out.println("you have 20% discount");
            int Amount=25000;
			int Dispercentage=25;
			int Discunt=(Amount*Dispercentage)/100;
			System.out.println("you have 30% discount");
			
		}else if(bill>=1000 && bill<5000){
			System.out.println("you have 10% discount");
		}else if(bill>=5000 && bill<=10000) {
			System.out.println("you have 20% discount");
		}else if(bill>=10000 && bill<=25000) {
			System.out.println("you have 30% discount");
		}else {
			System.out.println("you have 35% discount");
		}
		
	}
      public static void main(String[] args) {
		  
    	  Discount D1=new Discount();
    	  D1.discount();
    	  System.out.println();
	}
}
