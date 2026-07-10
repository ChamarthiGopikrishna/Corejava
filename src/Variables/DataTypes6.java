package Variables;

public class DataTypes6 {
	int id=10;// initialization
	int Gk;// declaration;
	
	
	public void test() {
		System.out.println(id);
		System.out.println(Gk);
		
		
		id=3235; // re-initialization
		System.out.println(id);
		
		id=3435;
		System.out.println(id);
		
		Gk=2345;
		System.out.println(Gk);
		
		Gk=3456;
		System.out.println(Gk);
	}
      public static void main(String[] args) {
		 
    	  DataTypes6 dt6=new DataTypes6();
    	  dt6.test();
	}
	
}
