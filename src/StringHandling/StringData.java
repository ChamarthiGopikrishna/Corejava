package StringHandling;

public class StringData {
	
	public static void main(String[] args) {
		String s1="java";
		String s2= new String ("Java");
		
		StringBuffer sb= new StringBuffer("Java");
		
		StringBuilder sbg= new StringBuilder("Java");
		
		
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(sb); // synchronized one thread  low per
		System.out.println(sbg); // aSynchronized multiple thread high per
	}

}
