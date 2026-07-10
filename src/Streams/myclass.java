package Streams;

	import java.util.Arrays;
	import java.util.Comparator;
	import java.util.List;
	import java.util.stream.Collectors;
	public class myclass {

	    public static void main(String[] args) {

	        Employee e1 = new Employee(1, "Gopikrishna", 40000, "Corejava", "Male", "TCS");
	        Employee e2 = new Employee(2, "Sagar", 35000, "MySql", "Male", "Infosys");
	        Employee e3 = new Employee(3, "Vijay", 45000, "IT", "Male", "HCLTech");
	        Employee e4 = new Employee(4, "Lokesh", 32000, "AWS", "Male", "TechMahindra");
	        Employee e5 = new Employee(5, "Karuna Sri", 30000, "Medical Coding", "Female", "IKS");

	        List<Employee> list = Arrays.asList(e1, e2, e3, e4, e5);

	        System.out.println("=== EVEN ID EMPLOYEES ===");
	        list.stream()
	                .filter(emp -> emp.getId() % 2 == 0)
	                .forEach(System.out::println);

	        System.out.println("\n=== SALARY * 2 FOR EVEN ID ===");
	        list.stream()
	                .filter(emp -> emp.getId() % 2 == 0)
	                .map(emp -> emp.getSalary() * 2)
	                .forEach(System.out::println);

	        System.out.println("\n=== SORT BY SALARY ===");
	        list.stream()
	                .sorted(Comparator.comparing(Employee::getSalary))
	                .forEach(System.out::println);

	        System.out.println("\n=== SALARY > 35000 ===");
	        list.stream()
	                .filter(emp -> emp.getSalary() > 35000)
	                .forEach(System.out::println);

	        System.out.println("\n=== MALE EMPLOYEES ===");
	        list.stream()
	                .filter(emp -> emp.getGender().equalsIgnoreCase("Male"))
	                .forEach(System.out::println);

	        System.out.println("\n=== NAMES ONLY ===");
	        list.stream()
	                .map(Employee::getName)
	                .forEach(System.out::println);

	        System.out.println("\n=== SECOND HIGHEST SALARY ===");
	        Employee secondHighest = list.stream()
	                .sorted(Comparator.comparing(Employee::getSalary).reversed())
	                .skip(1)
	                .findFirst()
	                .orElse(null);

	        System.out.println(secondHighest);
	    }
	}

