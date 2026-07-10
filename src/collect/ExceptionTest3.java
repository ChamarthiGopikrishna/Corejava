package collect;

public class ExceptionTest3 {
	
	
	public int test() {
	try {
		int i=100;
		int j=-1;
		int k = i/j;
		System.out.println(k);
		System.out.println("Try bloks");
		return 10;
	}catch (Exception e) {
		System.out.println("CAtch Block");
		e.printStackTrace();
		return 45;
	}finally {
		System.out.println("Finally Block");
		return 0;
		
	}
	}
public static void main(String[] args) {
	ExceptionTest3 ee= new ExceptionTest3();
	System.out.println(ee.test());
}
}
