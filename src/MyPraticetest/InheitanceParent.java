package MyPraticetest;

public class InheitanceParent extends InheritanceTestGrandp {
	public void house() {
		System.out.println("parent house");
	}public void gold() {
		System.out.println("parent gold");
	} public void chain() {
		System.out.println("Parent Chain");
	}
 public static void main(String[] args) {
	InheitanceParent i1=new InheitanceParent();
	i1.house();
	i1.gold();
	i1.chain();
}
}
