package collect;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class SetTest {
	
	public void hashsetTest() {
		Set<Integer> hs=new HashSet<Integer>();
		hs.add(21);
		hs.add(34);
		hs.add(13);
		hs.add(54);
		hs.add(34);  /// set- is deson't allow duplicates
		hs.add(12);  // hash- it deosn't follow insertion order
		hs.add(66);
		hs.add(null);
		hs.remove(21);   // null value is a zero we allow the null value HashSet
		for(Integer Roko:hs) {
			System.out.println(Roko);
			
		}
	}
		public void LinkedListTest() {
			List<String> L=new LinkedList<String>();
			L.add("GOPIKRISHNA");
			L.add("RAM");
			L.add("vani");
			L.add("santhosh");
			L.add("GAnesh");
			L.add("RAM");
			L.add(null);
			//L.remove();
			
			for(String jaya:L) {
				System.out.println(jaya);
			
		}
		}	
			public void Treeset() {
				Set<Integer> v=new TreeSet<Integer>();
				v.add(12);
				v.add(54);
				v.add(23);
				v.add(23);
			//	v.add(null);
				v.remove(12);
				
			for(Integer Gopi:v) {
				System.out.println(Gopi);
				
			}
	}
public static void main(String[] args) {
	SetTest s=new SetTest();
	//s.hashsetTest();
	s.LinkedListTest();
	//.Treeset();
	}
}
