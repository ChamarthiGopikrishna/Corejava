package Methods;

public class MethodTest1 {
	
	//instance method-
	public byte id( ) {
		return 97;
	}
	public short num() {
		return 4321;
	}
	
	public int Num() {
		return 12345674;
	}
	  
	public Long Val() {
		return 123456787000484L;
	}
	  
	public float id1() {
		return 123452326;
	}
	  
	public double id2() {
		return 12345758;
	}
	 public boolean id3() {
		 return false;
	 } 
	 
	 
	public static void main(String[] args) {
	MethodTest1 mt1=new MethodTest1();
		byte idval=mt1.id();
		System.out.println(idval);
		
		 short B=mt1.num();
		System.out.println(B);
		
		 int c=mt1.Num();
		System.out.println(c);
		
		long C=mt1.Val();
		System.out.println(C);
		
		float c1=mt1.id1();
		System.out.println(c1);
		
		double c2=mt1.id2();
		System.out.println(c2);
		
		boolean c3=mt1.id3();
		System.out.println(c3);
		
	}
	

}
