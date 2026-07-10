package MyPraticetest;

public class methodsB {
	public int percen() {
		int clothes=34500;
		int pant=1400;
		int shirt=100;
		int total=clothes+pant+shirt;
		return total;
	}
    public int miniperc(int percentage) {
    	int underwear=200;
    	int sandles=400;
    	int belt=100;
    	int total=underwear+sandles+belt;
    	int percentage1=total*percentage/100;
    	int finalBill=total-percentage;
    	return finalBill;
    	
    }
    	public void usebill() {
       int minihome=miniperc(10);
       System.out.println(minihome);
    }
    	
    	public int maxperc(int dispercantage) {
    		int sunglass=2000;
    		int facewashcream=300;
    		int total=sunglass+facewashcream;
    		int percentage2=total*dispercantage/100;
    				int totalBill=total-dispercantage;
    		return totalBill;
    	}
    	public void personalusebill() {
    		int personal=maxperc(33);
    		System.out.println(personal);
    	}
    	
    	
    	public static void main(String[] args) {
			methodsB m2=new methodsB();
			m2.usebill();
			m2.personalusebill();
			System.out.println(m2);
		}
    }

