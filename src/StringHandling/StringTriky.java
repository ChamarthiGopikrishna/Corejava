package StringHandling;

public class StringTriky {
	public  void m1(String s1) {
		System.out.println("String JAVA");
		
	} public void m1(StringBuffer sb) {
		System.out.println("StringBuffer JAVA");
	} public void m1(StringBuilder sbu) {
		System.out.println("StringBuilder");
		
	}public static void main(String[] args) {
		StringTriky ss=new StringTriky();
		//ss.m1(null);
		
		ss.m1(" String JAVA");
		StringBuffer sb=new StringBuffer("STringBuffer JAVA");
		ss.m1(sb);
	    StringBuilder sbu=new StringBuilder("STringBuilder");
	    ss.m1(sbu);
	}

}
