package oops;

public class insurance {
	public void caculatepremium(int amount,String history) {
		System.out.println("Insurence"+amount+history);
	}
  public static void main(String[] args) {
	insurance i1=new insurance();
	i1.caculatepremium(1000,"General");
	
}
}
