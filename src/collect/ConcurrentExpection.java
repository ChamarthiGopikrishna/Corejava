package collect;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

public class ConcurrentExpection {
	public void onMap() {
		Map<Integer, String> m=new ConcurrentHashMap<Integer, String>();     ///// very imp();
		m.put(112, "Gopi");
		     m.put(109, "Ramesh");
		           m.put(110, "Ganesh");
		                m.put(108, "Suresh");
		for(Entry<Integer, String> entry:m.entrySet()) {
			System.out.println(entry);
			
			      m.remove(109);
			
}System.out.println("========================");
		
for(Entry<Integer, String>entry:m.entrySet()) {
			System.out.println(entry);
		}
	}
		             public void onList() {
			              List<Integer> list=new CopyOnWriteArrayList<Integer>();
			                     list.add(22);
			                           list.add(12);
		                                 	list.add(13);
			                                      list.add(15);
			                                            list.add(16);
			for(Integer val:list) {
				System.out.println(val);
				list.add(14);
				if(val==15);
				
		}
			for(Integer val:list) {
				System.out.println(val);
			}
		}	
			public void onSet() {
				Set<Integer> li=new CopyOnWriteArraySet<Integer>();
				li.add(55);
				li.add(34);
				li.add(36);
				li.add(38);
				li.add(39);
				
				for(Integer val1:li) {
					System.out.println(val1);
					//if(val1==38)
					li.add(37);
					
					
			} System.out.println("======================");
				for(Integer val1:li) {
					System.out.println(val1);
				}
	}
public static void main(String[] args) {
	ConcurrentExpection c=new ConcurrentExpection();
	//c.onMap();
	//c.onList();
	c.onSet();
}
}
