package functional;

import java.util.function.Function;

public class FunctionTest {
public static void main(String[] args) {
	Function<String, Integer> ss=new Function<String, Integer>() {
		
		@Override
		public Integer apply(String t) {
			return t.length();
		}
	};
	Integer val=ss.apply(".naxt sagar");
	System.out.println(val);
	
	
	Function<String, Integer> ss1=t-> {
			return t.length();
		
	};
	Integer val1=ss1.apply(".naxt sagar 420");
	System.out.println(val1);

	
	
	
}
}
