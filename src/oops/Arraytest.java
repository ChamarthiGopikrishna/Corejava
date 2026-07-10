package oops;

public class Arraytest {
	// collection of elements of same type or 
	
	// int i=10;
	// int j=20;
	// int l=30
	
	public void test1() {
		// int -- datatype 
		//arr- reference symbol
		// new- keyword
		//[5]-length of array
		
		
		int arr []=new int [5];
		arr[0]=10;
		arr[1]=14;
		arr[2]=37;
		arr[3]=39;
		arr[4]=50;
		
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		System.out.println(arr[3]);
		System.out.println(arr[4]);
        System.out.println("========");
        
        for(int i=0; i<arr.length;i++) {
        	System.out.println(arr[i]);
        	

        	
        }
 
        }
	public void test2() {
		String Birlaproduct[]={"VI","brilsoft","Utratech","indriya"};
		System.out.println(Birlaproduct[0]);
		System.out.println(Birlaproduct[1]);
		System.out.println(Birlaproduct[2]);
		System.out.println(Birlaproduct[3]);
		
		System.out.println("============");
		
		for(int i=0;i<Birlaproduct.length;i++) {
			System.out.println(Birlaproduct[i]);
			System.out.println(":::::::::::::::::");
			
			
			for(String val:Birlaproduct) {
				System.out.println(val);
				
			}
		}
		
        
}
	public static void main(String[] args) {
		Arraytest a=new Arraytest();
		a.test1();
		a.test2();
	}
}
