package Multi;

public class Uber extends Thread {
	
	@Override
	public void run() {
		order();
	}
     public  void order () {
    	synchronized (this) {
			
		
    	 for(int i=0; i<32;i++) {
    		 System.out.println("LOOP-1 Thread:"+ Thread.currentThread().getId());
    	 }
    	 }
     for(int i=0;i<32;i++) {
    	 System.out.println("LOOP-2 Thread::"+ Thread.currentThread().getId());
     }
}
     public static void main(String[] args) {
			Uber u1=new Uber();
			Thread t1=new Thread(u1);
			t1.start();
			
			Thread t2=new Thread(u1);
			t2.start();
			
			Thread t3=new Thread(u1);
			t3.start();
		}
}