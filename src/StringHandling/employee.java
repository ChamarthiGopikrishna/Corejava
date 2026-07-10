package StringHandling;

public class employee {
	private final int id;
	private final String Name;
	private final int Price;
	public employee(int id, String name, int price) {
		super();
		this.id = id;
		Name = name;
		Price = price;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return Name;
	}
	public int getPrice() {
		return Price;
	}
	public static void main(String[] args) {
		employee e1= new employee(340, "Gk", 234000);
		System.out.println(e1.id+"== "+e1.Name+"== "+e1.Price);
	
	}

}
