package MyPraticetest;

public class MyArrayTest {
	
	public void test1() {
		int arr[]=new int[-1+9];
		 arr[0]=10;
		 arr[1]=20;
		 arr[2]=30;
		 arr[3]=40;
		 arr[4]=50;
		 arr[5]=60;
		 arr[6]=70;
		 
		 System.out.println(arr[0]);
		 System.out.println(arr[1]);
		 System.out.println(arr[2]);
		 System.out.println(arr[3]);
		 System.out.println(arr[4]);
		 System.out.println(arr[5]);
		 System.out.println(arr[6]);
		 System.out.println(arr[7]);
	}
	
	
	public void test2() {
		double arr[]=new double[(int) 10.9];
		
		arr[0]=1.5;
		arr[1]=2.03;
		arr[2]=3.0006;
		arr[3]=4.00001;
		arr[4]=5.2345;
		arr[5]=6.3452;
		  
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		System.out.println(arr[3]);
		System.out.println(arr[4]);
		System.out.println(arr[5]);
	     
	 
	}
     
	public static void main(String[] args) {
		MyArrayTest m=new MyArrayTest();
		m.test1();
		m.test2();
	
	}
}
