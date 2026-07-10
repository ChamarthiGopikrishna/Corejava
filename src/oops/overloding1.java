package oops;

public class overloding1 {
	
	public void test() {
		System.out.println("zero par.....");
	}public void test(int id) {
		System.out.println("sigle par......"+id);
	}public void test(int id,String name) {
		System.out.println("2nd par...."+name);
	}public void test(String name, char Ch,int id ) {
		System.out.println("3rd par....."+name);
	}
	
   public static void main(String[] args) {
	overloding1 ov1=new overloding1();
	ov1.test();
	ov1.test(45);
	ov1.test(67, "Gopi");
	ov1.test("Gopich", 'g', 42);
	System.out.println();
}
}
