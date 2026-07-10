package collect;

public class ArrayTest {
	public static void main(String[] args) {
		
	
	int arr[]=new int[5];
	arr[0]=5;
	arr[1]=14;
	arr[2]=34;
	arr[3]=43;
	arr[4]=54;   //default value is zero and 
	
	System.out.println(arr[0]);
	System.out.println(arr[1]);
	System.out.println(arr[2]);
	System.out.println(arr[3]);
	System.out.println(arr[4]);
	System.out.println("============");
	for(int i=0;i<arr.length;i++) {
		System.out.println(arr[i]);
	}
	System.out.println("================================");
	for(int value:arr) {
		System.out.println(value);
	}
}
}