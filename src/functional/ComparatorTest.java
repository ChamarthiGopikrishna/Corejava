package functional;

import java.util.Comparator;

public class ComparatorTest {
	public static void main(String[] args) {
		Comparator<Integer> c=new Comparator<Integer>() {
			
			@Override
			public int compare(Integer o1, Integer o2) {
				return o1.compareTo(o2);
			}
		};
		System.out.println(c.compare(25, 43));
		
Comparator<Integer> c1=(Integer o2, Integer o3)-> {
				return o2.compareTo(o3);
			
		};
		System.out.println(c1.compare(28, 45));

	}

}
