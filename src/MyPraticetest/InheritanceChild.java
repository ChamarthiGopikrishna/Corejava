package MyPraticetest;

public class InheritanceChild extends InheitanceParent {
	public void bike() {
		System.out.println("child bike");
	}public void car() {
		System.out.println("child car");
	} public void pen() {
		System.out.println("child pen");
	}
 public static void main(String[] args) {
	InheritanceChild i2=new InheritanceChild();
	i2.bike();
	i2.car();
	i2.pen();
	
}
}
