package except;

public class ThrowsTest {
	
	public void m1()throws InterruptedException{
		Thread.sleep(3000);
		System.out.println("m1 method");
		
	}
	public void m2()throws InterruptedException{
		System.out.println("m2 method...");
		m1();
	}
	public void m3() throws InterruptedException {
		m1();
	}
	public static void main(String[] args) throws InterruptedException {
		ThrowsTest t=new ThrowsTest();
		t.m1();
	}
}
