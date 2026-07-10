package oops;

public  abstract class NSE {
  
	// hide the un-necessary data= abstract methods 
	// show the necessary data=normal methods
	
	public void stockInform() {
		System.out.println("tcs,Infosys,Zamato,jio,mrf,wipro");
	}
	
	public void ipo() {
		System.out.println("blinkit,zepto,flipkart,amazon,record studios,data bricks");
	}
	
	public void holidays() {
		System.out.println("aug 15,jan 26,may 1st,dec 25");
	}
	
	public abstract void brokeragecharges();// data hiding
	
	public NSE() {
		// we can create constructor
		System.out.println("constructor.....$");
		
		
		
	}
	
	{
		System.out.println("Instance Blocks...");
	}
	static {
		System.out.println("Static Blocks;");
}

	
}
