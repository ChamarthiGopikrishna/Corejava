package collect;

public class Employee {
	
	int id;
	String name;
	int salary;
	
	
@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}


public static void main(String[] args) {
	Employee e1=new Employee();
	e1.id=101;
	e1.name="ramu";
	e1.salary=23412;
	System.out.println(e1.id+"  "+e1.name+" "+e1.salary);
	System.out.println(e1);
	
	Employee e2=new Employee(); // object  to  copying shallow copy
	e2=e1;
	System.out.println("E2 Ref...."+e2);
	
	Employee e3=new Employee(); // deep copy
	e3.id=e1.id;
	e3.name=e1.name;
	e3.salary=e1.salary;
	System.out.println("E3 ref..."+e3);
	
}

}


