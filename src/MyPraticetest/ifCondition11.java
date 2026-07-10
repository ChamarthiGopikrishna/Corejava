package MyPraticetest;

public class ifCondition11 {
 public void marks() {
	 int marks=85;
 

 if(marks>75 && marks<=100) {
	 System.out.println("student 1st class pass:::"+ marks);
 } else if(marks>50 && marks<75) {
	 System.out.println("student pass 2nd class:::"+ marks);
 } else if(marks>35 && marks<50) {
	 System.out.println("student pass 3rd class:::" + marks);
 } else {
	 System.out.println("student fail");
 }
 

	 
 }
 
 public static void main(String[] args) {
	ifCondition11 ii=new ifCondition11();
	ii.marks();
}
}
