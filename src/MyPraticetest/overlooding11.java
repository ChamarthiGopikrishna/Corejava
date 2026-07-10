package MyPraticetest;

public class overlooding11 {
	public void Ramakrishna() {
		System.out.println("zero paramerter");
	}public void Ramakrishna(int id) {
		System.out.println("single par..."+id);
	}public void Ramakrishna(int id,String Name) {
		System.out.println("2nd par....");
	}public void Ramakrishna(int id,String Name,char c) {
		System.out.println("3rd par...");
	}
public static void main(String[] args) {
	overlooding11 ov1=new overlooding11();
	ov1.Ramakrishna();
	ov1.Ramakrishna(24);
	ov1.Ramakrishna(43, "Gk Rock");
	ov1.Ramakrishna(54, "Moms", 'r');
	}
}
