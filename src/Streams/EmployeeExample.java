package Streams;

import java.util.Arrays;
import java.util.List;

public class EmployeeExample {
 public static void main(String[] args) {

	        Employee e1 = new Employee(1, "Gopikrishna", 40000,"Corejava", "Male", "TCS");

	        Employee e2 = new Employee(2, "Sagar", 35000,"MySql", "Male", "Infosys");

	        Employee e3 = new Employee(3, "Vijay", 45000,"IT", "Male", "HCLTech");

	        Employee e4 = new Employee(4, "Lokesh", 32000,"AWS", "Male", "TechMahindra");

	        Employee e5 = new Employee(5, "Karuna Sri", 30000,"Medical Coding", "Female", "IKS");

	        List<Employee> list = Arrays.asList(e1, e2, e3, e4, e5);

	        list.stream()
	            .filter(emp -> emp.getId() % 2 == 0)
	            .map(emp -> emp.getSalary() * 2)
	            .sorted()
	           // .distinct()
	            .limit(3)
	            .skip(1)
	            .forEach(System.out::println);
	    }
	}