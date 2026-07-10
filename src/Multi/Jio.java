package Multi;

public class Jio extends Thread {
	
	
	public synchronized void run() {
		// allow only one thread at a time synchronized word use cheyatam vall aa
		
		for(int i=0;i<45;i++) {
			System.out.println("Thread Id:: "+Thread.currentThread().getId());
			
			
		}
	}
	
	public static void main(String[] args) {
		Jio j1=new Jio();
		Thread t1=new Thread(j1);
		t1.start();
		
		Thread t2=new Thread(j1);
		t2.start();
		
		Thread t3=new Thread(j1);
		t3.start();
	}

}
