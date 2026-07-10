package features;

import java.util.Arrays;
import java.util.List;

public class FlatMapTest {
	public static void main(String[] args) {
		List<Integer>list1=Arrays.asList(2,4,5,8,9,3);
		List<Integer>list2=Arrays.asList(12,14,15,18,19,13);
		List<Integer>list3=Arrays.asList(21,24,25,28,29,23);
		
		
		List<List<Integer>> list=Arrays.asList(list1,list2,list3);
		 list.stream()
		     .flatMap(x->x.stream())
		     .filter(x->x%2==0)
		     .forEach(System.out::println);
		
	}

}
