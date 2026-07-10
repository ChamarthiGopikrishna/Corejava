package functional;

import java.util.function.Predicate;

public class PredicateTest {
public static void main(String[] args) {
	Predicate<Integer> p=new Predicate<Integer>() {
		
		@Override
		public boolean test(Integer t) {

			return t%2==0;
		}
	};
	Boolean result=p.test(7);
	System.out.println(result);
	

	
Predicate<Integer> p1=t->t%2==0;
		

	Boolean result1=p1.test(10+6);
	System.out.println(result1);
	
	
}
}
