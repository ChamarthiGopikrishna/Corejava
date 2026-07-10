package MyPraticetest;

public class arrayList {
public static void main(String[] args) {
	
	int arr[]=new int [5];
	arr[0]=33;
	arr[1]=32;
	arr[2]=43;
	arr[3]=53;
	arr[4]=66;
	System.out.println(arr[0]);
	System.out.println("=====================");
	System.out.println(arr[1]);
	System.out.println("=======================");
	System.out.println(arr[2]);
	System.out.println("=======================");
	System.out.println(arr[3]);
	System.out.println("========================");
	System.out.println(arr[4]);
	System.out.println("=======================");
	
	
	for(int i=0; i<arr.length;i++) {
	System.out.println(i);
	System.out.println("==============================");
	
	for(int val:arr) {
	System.out.println(val);
}


}

}

}
