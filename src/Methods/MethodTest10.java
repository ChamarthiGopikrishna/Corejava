package Methods;

public class MethodTest10 {
  
	public void gopi1() { // instance method
		System.out.println("instance method");
		
		int id=30; // local variable-stack memory
		System.out.println(id);
	}
	public void gopi2() {
		System.out.println("static method");
	}
	
	public static void main(String[] args) {
		MethodTest10 mt10=new MethodTest10();
		mt10.gopi1();
		mt10.gopi2();
	}
}
