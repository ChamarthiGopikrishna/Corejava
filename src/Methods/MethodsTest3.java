package Methods;

public class MethodsTest3 {
	public int mobiles() {
		int samsung=45000;
		int apple=136666;
		int total=samsung+apple;//45000+13666
		return total;
}
     public int Ac() {
    	 int Samsung=67000;
    	 int Lg=74000;
    	 int total=Samsung+Lg;
    	return total;
    	
    	
    	
     }
     public int total() {
		//MethodTest3 mt3=new MethodTest3();
    	 int Home=mobiles();
    	 int Achome=Ac();
    	 int totalBill=Home+Achome;
    	 return totalBill;
    	 
    	 }
     public static void main(String[] args) {
    	 MethodsTest3 mt3=new MethodsTest3();
    	 int totalBill=mt3.total();
    	 System.out.println("totalBill::"+totalBill);
    	 
	}
}

