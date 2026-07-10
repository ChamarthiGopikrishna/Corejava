package collect;

public class Child extends parent {
	
	public void bike() {
		System.out.println("child Bike...");
	}
  public void House() {
	  System.out.println("Child house..");
  }
  
  public static void main(String[] args) {
	parent p=new parent();
	p.house();
	p.Land();
	
	System.out.println("========================");
	
	
	Child c=new Child();
	c.House();
	c.bike();
	c.Land();

	System.out.println("========================");
	
	
	// super class ref= child class object
  // we can't acess sub class specific method	
	
	parent p1=new Child();
	p1.house();
	p1.Land();
	////p1.bike();
}
}
