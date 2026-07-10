package oops;

public class Employee {
 int id;
 String name;
 long salary;
 // java will provide zero arg default contructor will override
 
 public Employee() {
	 
 }
 public Employee(int i, String s) {
	 id=i;
	 name=s;
 }               
                 // 102         gopi      437899L
 public Employee(int id,String name,long salary) {
	 super();
	 this.id=id;
	 this.name=name;
	 this.salary=salary;
	
	 
 }
 public static void main(String[] args) {
	Employee e=new Employee();
	System.out.println();
	System.out.println();
	System.out.println();
	System.out.println("=======");
	
} 
	 
}
 
 
