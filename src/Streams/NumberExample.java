package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;
import java.util.stream.Collectors;

public class NumberExample {
	public static void main(String[] args) {
	List<Integer> list=Arrays.asList(2,3,4,6,7,4,3,5,34,22,56,78,98,88);
	   
	list.stream()
	    .filter(x-> x%2==0) // stream is return to stream next step but  forEach can't return next value 
	    .map(x->x*2) ///to apply the logic
	    .sorted()  //to sort the data
	    .distinct()  // to avoid duplicates
	    .limit(6)   // to get the n number of records
	    .skip(3)    // the skip the n number of records
	    .forEach(x-> System.out.println(x));
	  System.out.println("======================================");
	 // list.stream().forEach(x-> System.out.println(x));  Stream lo values we can't change same value vastaye 
	  
	  List<Integer> oddList=list.stream().filter(x->x%2==0).collect(Collectors.toList());
	  oddList.stream().forEach(x->System.out.println(x));
	  
	  System.out.println("===== min && max && count=====");
	  
	  OptionalInt min=list.stream().mapToInt(x->x).min();
	  System.out.println("MINUMUM::"+min);
	  
	  int max=list.stream().mapToInt(x->x).max().getAsInt();
	  System.out.println("MAXIMUM:::"+max);
	  
	  
	  long count=list.stream().mapToInt(x->x).count();
	  System.out.println("COUNT::"+count);
	  
	  int sum=list.stream().mapToInt(x->x).sum();
	  System.out.println("SUM::"+sum);
	  
	  double avg=list.stream().mapToInt(x->x).average().getAsDouble();
	  System.out.println("avarage::"+avg);
	  
	  System.out.println("=========== findMatch&& findany");
	  
	  Integer findany=list.stream().findAny().get();
	  System.out.println("FindAny::"+ findany);
	  
	  Integer findFrist=list.stream().findFirst().get();
	  System.out.println("FIND FIRST:::"+findFrist);
	  
	}

}
