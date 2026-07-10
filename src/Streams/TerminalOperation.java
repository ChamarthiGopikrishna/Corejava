package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class TerminalOperation {
	public static void main(String[] args) {
		IntStream.range(1, 23).forEach(System.out::println);
		System.out.println("==================parlel");
		IntStream.range(1, 20).forEach(System.out::println);
		
		System.out.println("forEachOrder");
		
		IntStream.range(1, 23).parallel().forEachOrdered(System.out::println);
		
		System.out.println("=================ToArray==================");
		
		
		List<Integer> list=Arrays.asList(1,3,4,2,6,7,8,9,2);
		
		Object[]obj=list.toArray();
		Object [] obj1=list.stream().toArray();
		Object [] obj2=list.stream().toArray(x->new Integer[x]);
		Integer [] arr2=list.stream().toArray(Integer[]::new);
		
		
		System.out.println("=======================Reduce===============================");
		int sum=list.stream().reduce((x,y)-> x+y).get();
		System.out.println(sum);
		
		list.stream().reduce((x,y)->Integer.min(x, y)).get();
		list.stream().reduce(Integer::max).ifPresent(System.out::println);
	}

}
