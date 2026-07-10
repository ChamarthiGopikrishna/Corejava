package Methods;

public class MethodTest6 {
	int total;    //intance variable-declaration
   public int Cars() {
	   int Bmw=5683939;
	   int Hond=547882;
	   total=Bmw+Hond;   // 
	   return total;
   }
      public int Ac() {
    	  int Lg=547373;
    	  int Sam=63879;
    	  total=Lg+Sam;
    	  return total;
      }
      
      public int Bike() {
    	  int Hero=5478339;
    	  int tvs=6478394;
    	  total=Hero+tvs;
    	  return total;
      }
      public int laptop() {
    	  int Dell=637748;
    	  int lenovo=688839;
    	  total=Dell+lenovo;
    	  return total;
      }
      
      
      public void FinalBills() {
    	  int BmwCars=Cars();
    	  int AcHome=Ac();
    	  int BikeHome=Bike();
    	  int laptopHome=laptop();
    	  int FinalBills=BmwCars+AcHome+BikeHome+laptopHome;
    	  System.out.println("FinalBills::"+FinalBills);
      }
      
      public static void main(String[] args) {
		MethodTest6 mt6=new MethodTest6();
		mt6.FinalBills();
	}
}
