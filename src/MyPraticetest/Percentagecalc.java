package MyPraticetest;

public class Percentagecalc {
  
	public void Studentpass() {
		int Marks=100;
		if(Marks>52) {
			System.out.println("student is pass");	
		}else {
			System.out.println("student is fail");
		}
	}public static void main(String[] args) {
		Percentagecalc p1=new Percentagecalc();
		p1.Studentpass();
		}
}
