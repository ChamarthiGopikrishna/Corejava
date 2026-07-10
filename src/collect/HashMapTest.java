package collect;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class HashMapTest {
	
	public void hashmaptest() {
		Map<String,String> Map=new HashMap<String, String>();
	  Map.put("Gopi1234","Gopikrishna");
	  Map.put("roko345", "rohit");
	  Map.put("gan2341", "Ganesh");
	  Map.put("raj2678", "Raju");
	  Map.put("Gan456", "Ganesh");
	  Map.put("sur567", "Suresh");
	  Map.put(null, "Rajesh");
	  Map.put("Gan345", null);
	  Map.put("Ram", null);
	  Map.put(null, "Thamudu");
	  Map.put(null, null);
	  Map.put(null, null);
	  
	  for(Entry<String, String> Entry:Map.entrySet()){
		 System.out.println(Entry);
		 // System.out.println(Entry.getKey()+"  "+Entry.getValue());
		 System.out.println("===========================================================");
	  }
	}  
	  public void LinkedHashMapTest() {
		  Map<String, String> Map=new LinkedHashMap<String, String>();
		  Map.put("raju2345", "Rajesh"); // insertion order
		  Map.put("GAn2334", "Ganesh");
		  Map.put("Gopi43566", "Gopikrishna");
		  Map.put("Kar234", "karthik");
		  
		  for(Entry<String, String> Entry:Map.entrySet()){
			  System.out.println(Entry);
		  System.out.println("============================================================");
	  }
	  }  
		 public void TreeMapTest() {
			  Map<String, String> Map=new TreeMap<String, String>();
			  Map.put("KAr2345", "Karthik");
			  Map.put("Raj3456", "Raju");
			  Map.put("JAy3425", "Jayaram");
			  Map.put("Aru3455", "Arun");
			  for(Entry<String, String>entry:Map.entrySet()) { // can't access Null Treemaptest 
				  System.out.println(entry);                   // this is follow sorting order
				  
			  System.out.println("============================================================");
		  }
		 }
		 public void HashTableTest() {
			 Map<Integer, String>Map=new Hashtable<Integer, String>();
			 Map.put(545, "Ramesh");
			 Map.put(345, "Suresh");
			 Map.put(42334, "GAnesh");
			 Map.put(6753, "Gopi");
			 Map.put(678, "GOPIKRISHNA");
			// Map.put(null, "GOOOP");
			// Map.put(654, null);
			 for(Entry<Integer, String>Entry:Map.entrySet()) { // HashTableTest anedi key and value ,null point allow cheyadu 
				 System.out.println(Entry);
				 System.out.println("==========================================================");
			 }
			 
			  
	  
	  
	}public static void main(String[] args) {
		HashMapTest h=new HashMapTest();
		h.hashmaptest();
		h.LinkedHashMapTest();
		h.TreeMapTest();
		h.HashTableTest();
		
		 
	}

}
