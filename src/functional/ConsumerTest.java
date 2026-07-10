package functional;

import java.util.function.Consumer;

public class ConsumerTest {
	
	public static void main(String[] args) {
		Consumer<Integer> con = new Consumer<Integer>() {
			
			@Override
			public void accept(Integer t) {
			System.out.print("LOve sagar value is "+t);
				
			}
		};
		con.accept(420);
		
Consumer<Integer> con2 =  t->System.out.println(". next sagar value is "+t);

       con2.accept(143);
				 
	}

}
