package oops;

public class Blocks {
	
	public Blocks() {
		System.out.println("constructor");
	}
	
public void m1() {// instance methods
	System.out.println("m1 instance method");
	
}
public static void m2() {// static method
	System.out.println("m2 ststic method");
}
{ // instance blocks
	System.out.println("instance blocks...");
}
static{ // static blocks
	System.out.println("static blocks...");
}
public static void main(String[] args) {
	Blocks b=new Blocks();  //object
	b.m1();
	Blocks.m2();
}
}
