package oops;

public class test1 extends test2 {
	int id;  // declaration
	int i=15; // instance variable
	public void m1(){ //instance method
		System.out.println(id);
		id=20; // initialization
		System.out.println(id);
		
		
		id=40; // re-initialization
		System.out.println(id);
		
		id=55;  // 
		System.out.println(id);
		
		
		int i=24; // local variable
		System.out.println(i);
		System.out.println(i);
		System.out.println(this.i);
		System.out.println(super.i);
		
	}
  
	public static void main(String[] args) {
		test1 t=new test1();
		t.m1();
	}
}
