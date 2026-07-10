package StringHandling;

public class StringTest2 {
	 public static void main(String[] args) {
		String s1="Java";
		String s2=new String("Gopi");  /// SCP == String content pool 
		 
		String s3="Java"; // literal --- stored SCP
		String s4="Gopi";
		 
		String s5=new String("Java"); // object -- stored heap/// and "" > SCP
		String s6= new String("Gopi");
		
		String s7= new String("Krishna");
		
		
		System.out.println(s1==s2);
		System.out.println(s1==s3);
		System.out.println(s1==s4);  // == compare the object reference
		System.out.println(s1==s5);
		System.out.println(s1==s6);
		System.out.println(s1==s7);
		
		//. equals compare the content -- it doesn't care about abject are same or not
		System.out.println("======================================");
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
		System.out.println(s2.equals(s3));
		System.out.println(s3.equals(s4));
		System.out.println(s4.equals(s6));
		System.out.println(s4.equals(s5));
		System.out.println(s5.equals(s6));
		System.out.println(s6.equals(s7));
	}

}
