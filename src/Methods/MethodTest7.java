package Methods;

public class MethodTest7 {
	
	public void gem1() {
		System.out.println("zero parameter");
	}
	 
	
	public void gem2(int id) {
		System.out.println("single parameter");
	}
	
	public void gem3(int id,String name) {
		System.out.println("2nd parameter");
	}
	
	
    public void gem4(int id,String name,int ProductVal) {
    	System.out.println("3rd parameter");
    }
    	 
    
    public static void main(String[] args) {
		MethodTest7 mt7=new MethodTest7();
		mt7.gem1();
		mt7.gem2(26);
		mt7.gem3(45, null);
		mt7.gem4(37,"gopi",100);
		System.out.println();
	}
    	}

    	
		
		
		
	
