package MyPraticetest;

public class InheritanceTestGrandp {
	public void test() {
		System.out.println("Test cls>>...");
	}public void house() {
		System.out.println("parent house");
	}public void land() {
		System.out.println("Parent Land");
	}
	
public static void main(String[] args) {
	InheritanceTestGrandp i=new InheritanceTestGrandp();
	i.test();
	i.house();
	i.land();
}
}
