package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class MethodReferenceTest {
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(1,3,5,2,6,8,10,12);
		
		list.stream()
		    .filter(x->x%2==0)
		    .map(x->x+2)
		    .forEach(x->System.err.println(x));
		
		
		System.out.println("Static method ::");
		
		list.stream()
		    .filter(x->Reference.evn(x))
		    .map(x->Reference.addition(x))
		    .forEach(x->System.out.println(x));
		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>");
		list.stream()
		    .filter(Reference::evn)
		    .map(Reference::addition)
		    .forEach(System.out::println);
		
		System.out.println("+++++++ Instance Method+++++++++");
		Reference rr=new Reference();
		list.stream()
	    .filter(x->rr.odd(x))
	    .map(x->rr.multiply(x))
	    .forEach(x->System.out.println(x));
		System.out.println("====== ::  ======");
		list.stream()
	    .filter(rr::odd)
	    .map(rr::multiply)
	    .forEach(System.out::println);
		
		System.out.println("Arbitory Type:::::");
		
		
		List<String> NamesList=Arrays.asList(".Sagar","Gopi","Ramesh","Suresh","NotifyAll Vijay");
		NamesList.stream()
		         .filter(x->x.contains("."))
		         .map(String:: toUpperCase)
		         .forEach(System.out::println);
		
		System.out.println("New Object::::::::::::::::::::::::::::::::::::::::::");
		
		Function<Integer, Student> fun=Student::new;
		Student ref =fun.apply(100);
		System.out.println(ref);
	  
		
	}

}
