package oops;

public class overloding3 {
	public void test(int id,String name) {
		System.out.println("int"+id);
	}public void test(String name,int id) {
		System.out.println("String"+name+ "int"+id);
	}
 public static void main(String[] args) {
	overloding3 ov3=new overloding3();
	ov3.test(67, "Gopikrishna");
	ov3.test("gk", 453);
}
}
