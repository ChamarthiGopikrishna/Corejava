package collect;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class ListTest {  ///<>generic objective type,,,// E- element type
	public void ArrayListTest() {
		List<Integer> al=new ArrayList<Integer>();
		
		al.add(45);
		al.add(20);
		al.add(35);
		al.add(40);
		al.add(50);  // default value 10,this a dynamic array if we add in any specific index move to forward direction 
		al.add(6, 45);  // if we remove  in any specific index move to back word direction 
		                 /// this is a dynamic array 
		
		for(int i=0;i<al .size();i++) {
			System.out.println(al.get(i));
			
		}
		System.out.println("=======================================");
		
		for(Integer coma:al) {
			System.out.println(coma);
		}
	
		
		
	} public void LinkedListTest() {
		List<String> ww=new  LinkedList<String>();
		
		ww.add("gopi");
		ww.add("ram");
		ww.add("nagaraju");
		ww.add("suresh");
		ww.add("mani");
		ww.remove(2); // index specific number formate iste aa oka index formate change avuthadi for example index 2 ane data echa so index 2 lo una data cahnge avuthadi
		//
		//ww.remove();  // index anedi ivakapothe edi aite 1st nunchi order start avuthundoo aa oka element andi remove avuthadi
		ww.add(2, "naresh");// index and format element add cheyochu
		
		System.out.println(ww.get(2));
		System.out.println("===========");
		for(String Names:ww) {
			System.out.println(Names);
		}
	}
	public void vectortest() {
		List<Integer> aa=new Vector<Integer>();
		aa.add(32);
		aa.add(42);
		aa.add(52);
		aa.add(62);
		aa.add(72);
		
		for(int memo:aa) {
			System.out.println(aa);
			
		}
	}
	
	public static void main(String[] args) {
		ListTest l1=new ListTest();
		l1.ArrayListTest();
		l1.LinkedListTest();
		l1.vectortest();
		}

}
