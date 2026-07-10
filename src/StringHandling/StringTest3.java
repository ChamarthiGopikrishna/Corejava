package StringHandling;

public class StringTest3 {
public static void main(String[] args) {
	String s="Gopikrishna";
	System.out.println(s.length());
	System.out.println(s.charAt(7));
	System.out.println(s.compareTo("Gopi"));
	System.out.println(s.concat("Gopi"));
	System.out.println(s.endsWith("a"));
	System.out.println(s.equals("Gopikrishna"));
	System.out.println(s.equalsIgnoreCase("Gopikrishna"));
	System.out.println(s.hashCode());
	System.out.println(s.indexOf("k"));
	System.out.println(s.indexOf("kri"));
	 
	String s2=" ";
	System.out.println(s2.isBlank());
	System.out.println(s2.isEmpty());
	System.out.println(s.replace("k", "r"));
	System.out.println(s.startsWith("G"));
	 char [] ch=s.toCharArray();
	 System.out.println(ch);
	 System.out.println(s.toUpperCase());
	 System.out.println(s.toLowerCase());
	 
	 String s3=" your Gopi Krishna";
	 String [] arr=s3.split("  ");
	 for(String word:arr) {
		 System.out.println(word);
	 }
}
}
