package functional;

import java.util.function.Supplier;

public class SupplierTest {
public static void main(String[] args) {
	Supplier<String> sup= new Supplier<String>() {
		
		@Override
		public String get() {
			
			return "Vijay toString";
		}
	};
	String val=sup.get();
	System.out.println(val);
	
Supplier<String> sup1=()-> "Vijay toString clone";
String val1=sup1.get();
System.out.println(val1);
		

}
}
