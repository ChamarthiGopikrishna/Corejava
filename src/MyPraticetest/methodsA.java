package MyPraticetest;

public class methodsA {
  
	
	public int mobiles() {
		int samsungmobile=24999;
		int lavamobile=15999;
		int nothingmobile=24999;
		int total=samsungmobile+lavamobile+nothingmobile;
		return total;
	}
	
	public int elec() {
		int Acloop=32455;
		int washingmichine=45000;
		int cool=34555;
		int total=Acloop+washingmichine+cool;
		return total;
	}
	
	public int kirana() {
		int toothpaste=40;
		int oil=299;
		int rice=2000;
		int total=toothpaste+oil+rice;
		return total;
	}
	
	public void test() {
		System.out.println("name of total bills");
	int	homeMobile= mobiles();
	System.out.println("mobiles:::"+homeMobile);
	int homeElc=elec();
	System.out.println("Elc::"+homeElc);
	int kiranaHome=kirana();
	int totaloverallBill=homeMobile+homeElc+kiranaHome;
	System.out.println("TotalBill::"+totaloverallBill);
	}
	public static void main(String[] args) {
		methodsA m1=new methodsA();
	m1.test();
		System.out.println(m1);
		
	}
}
