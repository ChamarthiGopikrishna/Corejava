package collect;

public class HashTest {
  public static void main(String[] args) {  //if the content is same hashcode will be same
	Integer i=10;                           // == compare the hashcode
	System.out.println(i.hashCode());      // .equals compare the content
	
	String s="Gopikrishna";
	System.out.println(s.hashCode());
	
	String s1="Ramesh";
	System.out.println(s1.hashCode());
	
	String s2="Ramesh";
	System.out.println(s2.hashCode());
	
	String s3="Roko";
	System.out.println(s3.hashCode());
	  
	
	System.out.println(s1.hashCode()== s2.hashCode()); /// s1.Hashcode and s2.Hashcode are both data same this is true:: s1 Ramesh and s2 ramesh both are same object
	System.out.println(s.hashCode()== s1.hashCode()); // s.hashcode and s1.hashcode same kadu kabati false vastadi  /// in case hash code anedi same vastadi apudu .equals ni use chesukoni content chusstadi
	
	
	
}
}
