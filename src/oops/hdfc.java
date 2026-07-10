package oops;

public class hdfc extends cred {
  public void moneytransfer() {
	  System.out.println("money transfer");
	  
  }
  @Override
  public void upipayment() {
	  System.out.println("upipayments....");
  }
  public void cheques() {
	  System.out.println("cheques...");
  }
  public static void main(String[] args) {
	hdfc h=new hdfc();
	h.moneytransfer();
	h.upipayment();h.cheques();
	h.shopping();
	h.creditscore();
	h.BillDeskprocess();
}
}
