package MyPraticetest;

public class methodsC {
	public int GKHome() {
		int gopikrishna=2000;
		int ramakrishna=2900;
		int balakrishna=2345;
		int total=gopikrishna+ramakrishna+balakrishna;
		return total;
	}public int IKhome() {
		int plastic=13245;
		int gas=1009;
		int oil=2456;
		int total=plastic+gas+oil;
		return total;
		}
	public void Homes() {
		int daddyshome=GKHome();
		int ammahomes=IKhome();
		int total=daddyshome+ammahomes;
		System.out.println("HOMESSS::"+total);
	}
	public static void main(String[] args) {
		methodsC m1=new methodsC();
	m1.Homes();
	}

}
