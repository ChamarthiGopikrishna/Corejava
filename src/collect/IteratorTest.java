package collect;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Vector;

public class IteratorTest {
	public void itrTest() {
		List<Integer> li=new ArrayList<Integer>();
		li.add(34);
		li.add(23);
		li.add(24);
		li.add(43);
		li.add(67);
		li.add(25);
		for(Integer val:li) {
			System.out.println(val);
		}
		System.out.println("========================");
		
		Iterator<Integer> itr=li.iterator();
		while(itr.hasNext()) { // Condition  true or false   ani check chestadi         /// hasnext()> it verifies wither the element is present or not 
			System.out.println(itr.next()); // next anedi element data ni output  chestdi
		}
	}
		public void ListIterTest() {
			List<String> li=new ArrayList<String>();
			li.add("Gopi");
			li.add("sagar");
			li.add("GAnesh");
			li.add("Santhosh");
			li.add("Teja");
			
			ListIterator<String> listitr=li.listIterator();
			while(listitr.hasNext()) {
				System.out.println(listitr.next());
		}
			System.out.println("=================");
			while(listitr.hasPrevious()) {
				System.out.println(listitr.previous());
			}
			
	}
		public void enumerateTest() {
			Vector<Integer> v=new Vector<Integer>();
			v.add(34);
			v.add(23);
			v.add(24);
			v.add(43);
			v.add(67);
			v.add(25);
	  
			Enumeration<Integer> en=v.elements();
			while(en.hasMoreElements()) {
				System.out.println(en.nextElement());
			}

			
		}
	public static void main(String[] args) {
		IteratorTest i=new IteratorTest();
		//i.itrTest();
		//i.ListIterTest();
		i.enumerateTest();
	}

}
