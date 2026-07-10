package MyPraticetest;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;

public class ListTest1 {
   public void arryListTest() {
	 ArrayList<Integer> a1=new ArrayList<Integer>();
	 a1.add(23);
	 a1.add(33);
	 a1.add(44);
	 a1.add(55);
	 a1.add(66);
	 a1.add(77);
	 System.out.println(a1);
	 
	 for(int i=0; i<a1.size();i++);
		 System.out.println(a1);{
			 for(Integer Gk:a1)
			 System.out.println(Gk);
			 
			 System.out.println("========================================");
		 }		 
		 
		 } public void LinkedListTest() {
			LinkedList<String> ll=new LinkedList<String>();
			ll.add("Ramesh");
			ll.add("suresh");
			ll.add("Gopikrishna");
			ll.add("ganesh");
			ll.add("varun");
			ll.remove();
			ll.add(3, "raja");
			System.out.println(ll);
			
			for(String names:ll) {
			System.out.println(names);
			
			}
			}
			
			public void vectorTest() {
				Vector<Integer> v=new Vector<Integer>();
				v.add(22);
				v.add(32);
				v.add(44);
				v.add(55);
				v.add(66);
				v.add(77);
				
				System.out.println(v);
				for(int Gk:v) {
					System.out.println(Gk);
				}
			
			
		 }			
					
			
		 {	 
		 
		 
		 }
	 
   public static void main(String[] args) {
	ListTest1 aa=new ListTest1();
	aa.arryListTest();
	aa.LinkedListTest();
	aa.vectorTest();
}
   
   
}
