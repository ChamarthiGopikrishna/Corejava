package Multi;

public class Airtel extends Thread { // extends thread method
	@Override
	public void run() {// over ride run method
		for(int i=40; i<45;i++) {
			System.out.println("run method..."+Thread.currentThread().getId());
		}
		
	}
	public static void main(String[] args) {
		Airtel a=new Airtel();// create a class object
		Thread t1=new Thread(a);//create a thread object
		t1.start();
		
		Thread t2=new Thread(a);//-17
		t2.start();
		Thread t3=new Thread(a);
		t3.start();
		Thread t4=new Thread(a);
		t4.start();
	}

}
