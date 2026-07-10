package collect;

public class GarbagecolletionTest {
	
	public static void main(String[] args) {
		String s1="Gopi";
		String s2="Krishna";
		String s3="Chamarthi";
		String s5="Null";
		String s4=s1.concat(s2+s3);
		System.out.println(s4);
// Garbage collector will collect un-usable objects ... Daemon thread -OS
		// before calling un-usable object it calls finalize();
		
		
		
		System.gc();
		
		
	}

}
