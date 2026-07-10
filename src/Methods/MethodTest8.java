package Methods;

public class MethodTest8 {
  int total;
  int discountprice;
  int finalBill;
  
	public int Ac(int discountpercentage) {
		int EcrCar=25000;
		int EcrBike=40000;
		int total=EcrCar+EcrBike;
		int discountprice=total*discountpercentage/100;
		int finalBill=total-discountprice;
		return finalBill;
	}
	
	  public void totalBill() {
		  int Achome=Ac(10);
		  System.out.println("Achome");
	}
	  public int clothes(int dispercentage) {
		  int shirt=2000;
		  int pant=2300;
		  int total=shirt+pant;
		  int dispercentage1=total*dispercentage/100;
		  int finalBill=total-dispercentage1;
		  return finalBill;
	  }
	  
	  public void TotalBill() {
		  int HomeClothe=clothes(20);
		  System.out.println("percentage:"+HomeClothe);
	  }
	  
	  public static void main(String[] args) {
		MethodTest8 mt8=new MethodTest8();
		mt8.TotalBill();
		mt8.totalBill();
		System.out.println(mt8);
	}
}
