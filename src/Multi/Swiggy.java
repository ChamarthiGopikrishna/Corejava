package Multi;

public class Swiggy extends Thread{
	@Override
	public void run() {
		order();
	}
      public static synchronized void order() {
    		  for(int i=0; i<23;i++) {
    		  System.out.println("Thread::"+Thread.currentThread().getId());
    	  }
      }
    
      public static void main(String[] args) {
		Swiggy s1=new Swiggy();
		Thread t1=new Thread(s1);
		t1.start();
		
		Thread t2=new Thread(s1);                   /// one objective create chesinapudu synchronized key word use cheyataam valana one by one order vastadi   
		t2.start();                                 /// ala kaunda multiple object create cheyatm valla one by one raadu ala rakapothe manam em cheyali ante
		                                            /// "Static" ane key word use cheyatm valla class lock create avuthadi so dani valla enni object create chesukunaa one by one order vastadi
		Swiggy s2=new Swiggy();
		
		Thread t3=new Thread(s2);
		t3.start();
		Thread t4=new Thread(s2);
		t4.start();
	}
}