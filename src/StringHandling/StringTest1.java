package StringHandling;

public class StringTest1 {
	public static void main(String[] args) {
		// string - objective data type
		// String - class
		// String -immutable class  this is having a final keyword class we can't extends with class and can't inheritance 
		// String - character array -collection of character
		
		
		String s1="Gopi";
		System.out.println(s1);
		
		char[] ch = {'g','o','p','i'};  // char array
		String s3=new String(ch);
		System.out.println(s3);
		
		
		
		String s4="Krishna"; /// variable ni literal ani antaru
		System.out.println(s4);
		String s5=new String("Gk"); // object - new object
		System.out.println("GK:::"+s5);
	}

}
