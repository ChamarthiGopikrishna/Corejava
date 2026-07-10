package Methods;

public class MethodTest5 {
	
  public int CellPhones() {
	  int Iphone=55400;
	  int Lava=35000;
	  int JioPhone=7000;
	  int total=Iphone+Lava+JioPhone;
	  return total;

  }
  public int Ac() {
	  int Lg=232526;
	  int sam=64847;
	  int total=Lg+sam;
	  return total;
  }
  
  public void CellPhoneBills() {
	  System.out.println("Name of mobile bills"); 
	  int CellHome=CellPhones();
	  int HomeAc=Ac();
	  int FinalmobileBills=CellHome+HomeAc;
	  System.out.println("FinalmobileBill::"+FinalmobileBills);
	  
	  
  }
  public static void main(String[] args) {
	   MethodTest5 mt5=new MethodTest5();
	   mt5.CellPhoneBills();
	   
}
}
