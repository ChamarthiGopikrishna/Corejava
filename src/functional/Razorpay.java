package functional;

public interface Razorpay {
	public abstract String payment(int val);
	public static void main(String[] args) {
		Razorpay rr= new Razorpay() {
			
			@Override
			public String payment(int val) {
	
				return "Payment super sucessful"+val;
			}
		};
		
		String Status1=rr.payment(122+33/2);
		System.out.println(Status1);
	

	
	Razorpay rr1= val->"Payment super sucessful . next Sagar"+val;
		

	
	String Status2=rr1.payment(210+210);
   System.out.println(Status2);
}
	
}

