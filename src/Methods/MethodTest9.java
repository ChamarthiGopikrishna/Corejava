package Methods;

public class MethodTest9 {
	int total;
	public int fashion() {
		int pant=1400;
		int shirt=3000;
		total=pant+shirt;
		return total;
	}public int mobiles() {
		int Lg=4000;
		int iphone=36000;
		total=Lg+iphone;
		return total;
	}public int discount(int bill,String catg) {//1500;mobile
		int discountprice=0;
		int discountamt=total;
		if(catg.equals("mobile")) {
			discountprice=10;
			discountamt=bill*discountprice/100;
			System.out.println("mobile discount amount is::"+discountamt);
				
			}
		return discountprice;
			}public void finalbill() {
		int homefasion=fashion();// 1500;
		int fashionDiscount=discount(homefasion,"Clothes");
		System.out.println("fashion discount amt::"+fashionDiscount);
	   }public void totalbill() {
			int mobilesbill=mobiles();//4000;
			int mobilediscount=discount(mobilesbill,"mobilesbill");
			System.out.println("mobile discount amt::"+mobilediscount);
		}public static void main(String[] args) {
		 MethodTest9 mt9=new MethodTest9();
		 mt9.totalbill();
		 mt9.finalbill();
		 
		 
		
	}  
}
    