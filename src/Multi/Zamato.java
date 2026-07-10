package Multi;

public class Zamato implements Runnable {
	 
	@Override
	public void run() { // Running 
		order();
		// dead
	}
	
	public void order() {
		for(int i=0;i<32;i++) {
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("order Id::"+Thread.currentThread().getId());
		}
		
		}
	public static void main(String[] args) {
		Zamato z1=new Zamato();
		Thread t1=new Thread(z1);
		t1.start();
		
		Thread t2=new Thread(z1);
		t2.start();
		t2.start();  /// t2 thread anedi : bron or new,> Runnable,> Runnig,>Dead
		                 // Runnig and dead madyalo waiting period vuntadi  danini  thraed sleep antaru
		               // okasari life cycle anedi run ayaka thraed t2 andi dead ayaepoindi.. so can't start the t2 tread
	}

}
