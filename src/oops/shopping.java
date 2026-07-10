package oops;

public class shopping {
 public void payment(int amount,String paymentType) {
	 System.out.println("amount:"+ amount+"  paymentType" + paymentType);
	 
 }
 public void payment(int amount,String paymentType,String upiid) {
	 System.out.println("amount:"+amount+"paymentType::"+paymentType+" upiId"+upiid);
 }
 public void payment(int amount,String paymentType,long cardnum) {
	 System.out.println("amount::"+amount+" paymentType:"+paymentType+"  cardnum:"+cardnum);
 }
 
 public static void main(String[] args) {
	shopping s=new shopping();
	s.payment(500, "cash");
	s.payment(1400, "upi","36288478392@ybl" );
	s.payment(4500, "card",2344468999L);
}
}
