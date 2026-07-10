package collect;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class BirlaProducts implements Comparable<BirlaProducts> {
	
	int pid;
	String Name;
	int price;
	public BirlaProducts(int pid, String name, int price) {
		super();
		this.pid = pid;
		Name = name;
		this.price = price;
	}
	
	
@Override
	public String toString() {
		return "BirlaProducts [pid=" + pid + ", Name=" + Name + ", price=" + price + "]";
	}


public static void main(String[] args) {
	BirlaProducts b1= new BirlaProducts(101, "idea", 200);
	BirlaProducts b2= new BirlaProducts(102, "pantloons",300);
	BirlaProducts b3=new BirlaProducts(103, "Birlasoft", 500);
	BirlaProducts b4=new BirlaProducts(105, "UtraTech", 600);
	BirlaProducts b5=new BirlaProducts(104, "cement",700);
	  
	
	List<BirlaProducts> list=new ArrayList<BirlaProducts>();
	list.add(b1);
	list.add(b2);
	list.add(b3);
	list.add(b4);
	list.add(b5);
	for(BirlaProducts obj:list) {
		System.out.println(obj);
		
	}
	
}


@Override
public int compareTo(BirlaProducts o) {
	//TODO Auto-generated method stub
	//return this.pid-o.pid;
	return this.Name.compareTo(o.Name);
}
}
