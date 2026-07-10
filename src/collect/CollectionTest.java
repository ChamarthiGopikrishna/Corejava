package collect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionTest { 
	public void collectio () {
		List<Integer> li=new ArrayList<Integer>();
		li.add(23);
		li.add(13);
		li.add(44);
		li.add(22);
		li.add(12);
		li.add(11);
		
		Collections.sort(li); // one by one order lo ravataniki
		Collections.reverse(li); // reverse order lo vastadi
		
		for(Integer val:li) {
			System.out.println(val);
		}
		Collections.unmodifiableList(li);
		List<Integer> Synclist=Collections.synchronizedList(li);
		Set<Integer> set=new HashSet<Integer>();
		Set<Integer> Syncset=Collections.synchronizedSet(set);
		
		HashMap<Integer, String> map=new HashMap<Integer, String>();
		Map<Integer, String> syncMap=Collections.synchronizedMap(map);
		List<Integer> List2=Arrays.asList(23,13,44,22,12,11);
		Integer arr[]= {23,13,44,22,12,11};
		List<Integer> List3=Arrays.asList(arr);
		Object[] arr2=List3.toArray();
	}
public static void main(String[] args) {
	CollectionTest c= new CollectionTest();
	c.collectio();
}
}
