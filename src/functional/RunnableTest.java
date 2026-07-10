package functional;

public class RunnableTest {

	    public static void main(String[] args) {
	    	Runnable r1=new Runnable() {
				
				@Override
				public void run() {
				System.out.println("Runnable method");
					
				}
			};
			r1.run();
			
	    	Runnable r2=()->System.out.println("Runnable method 1");
			r2.run();

	    	
	    }
	}
