package MyPraticetest;

public class ifcondition{
	public void  marks() {
		int marks=57;
	
	if(marks>35) {
		System.out.println("student pass");
		
	}else if(marks>=35  && marks<50) {
		System.out.println("student 3rd class pass");
	}else if(marks>=50 && marks<75) {
		System.out.println("student 2nd pass");
	}else if(marks>=75 && marks<100) {
		System.out.println("student pass 1st class");
	}if(marks<35) {
		System.out.println("student fail");
	}
	
	}public static void main(String[] args) {
		ifcondition c1=new ifcondition();
		c1.marks();
	}
}

