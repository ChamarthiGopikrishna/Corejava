package Methods;
public class Method2 {
  
	public int mobiles() {
	int samsung=45000;
	int apple=136666;
	int total=samsung+apple;//45000+13666
	return total;
	}
	
	 public int Laptops() {
		  int Dell=76000;
		  int apple=90000;
		  int total=Dell+apple;//76000+90000
		  return total;
	  }
	  public int Tv() {
	    	int Redmi=24000;
	    	int Lg=43000;
	    	int total=Redmi+Lg;//24000+4300
	    	return total;
	    	
	    }
	    
	    public int Ac() {
	    	int Lg=43000;
	    	int Acer=54000;
	    	int total=Lg+Acer;//43000+54000
	    	return total;
	    }
	      
	  
	  public static void main(String[] args) {
		Method2 mt2=new Method2();
		int shopName=mt2.mobiles();
		System.out.println("shopName::"+shopName);
		
		int Store=mt2.Laptops();
		System.out.println("Store::"+Store);
		
		int Etc=mt2.Tv();
		System.out.println("Etc::"+Etc);
		
		int Abc=mt2.Ac();
		System.out.println("Abc::"+Abc);
		int totalBill=shopName+Store+Etc+Abc;
		System.out.println("totalBill::"+totalBill);
		
		
	
}
}
