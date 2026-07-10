package collect;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TataProduct  {
	int id;
	String Name;
	int price;
	public TataProduct(int id, String name, int price) {
		super();
		this.id = id;
		Name = name;
		this.price = price;
	}
	
	public static void main(String[] args) {
		TataProduct t1=new TataProduct(101, "Tata Motors", 9000);
		TataProduct t2=new TataProduct(105, "Tcs", 90888);
		TataProduct t3=new TataProduct(103, "voltas", 80000);
		TataProduct t4=new TataProduct(104, "tanishq", 100000);
		TataProduct t5=new TataProduct(102, "tata steel", 25444);
		
		List<TataProduct> list = Arrays.asList(t1,t2,t3,t4,t5);
		//Collections.sort(list);
		//Collections.sort(list, new BasedonName());
		//Collections.sort(list, new BasedonId());
		//Collections.sort(list, new BasedonPrice());
		 
		String Property ="name";
		if(Property.equals("id")) {
			Collections.sort(list,new BasedonId());
		} else if(Property.equals("name")) {
				Collections.sort(list,new BasedonName());{
}
				}else if(Property.equals("Price")) {
					Collections.sort(list, new BasedonPrice());
				}
			/*String ordeType="DESC";
			if(ordeType.equals("DESC")) {
				Collections.reverse(list);
			}*/
			
		
		
		
		
		
		
		for(TataProduct obj:list) {
			System.out.println(obj);
		}
	}

	@Override
	public String toString() {
		return "TataProduct [id=" + id + ", Name=" + Name + ", price=" + price + "]";
	}
	

}
