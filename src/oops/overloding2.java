package oops;

public class overloding2 {
	public void test(int id) {
		System.out.println("single par.."+id);
	}public void test(String name) {
		System.out.println("double par.."+ name);
	}public void test(double amt) {
		System.out.println("thr par..."+amt);
	}
  public static void main(String[] args) {
	overloding2 ov2=new overloding2();
	ov2.test(345);
	ov2.test(45);
	ov2.test("Gk");
}
}
