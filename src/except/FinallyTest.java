package except;

public class FinallyTest {
 // either we are getting exception or not always finally block will execute
	
	
	public void m1() {
		try {
			int i=200;
			int j=0;
			int k=i/j;
			System.out.println(k);
			System.out.println("try block");
			
		}catch(Exception e) {
			System.out.println("catch block");
			e.printStackTrace();
		}finally {
			System.out.println("finally block");
		}
	}
	public static void main(String[] args) {
		FinallyTest f=new FinallyTest();
		f.m1();
	}
}
