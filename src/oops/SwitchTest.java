package oops;

public class SwitchTest {
	public static void main(String[] args) {
		int day=1+2;
	
		switch(day) {
		case 1:
			System.out.println("day-1 Monday");
			break;
		case 2:
			System.out.println("day-2 tuesday");
			break;
		case 3:
			System.out.println("day-3 wednesday");
			break;
		case 4:
			System.out.println("day-4 thursday");
			break;
		case 5:
			System.out.println("day-5 friday");
			break;
		case 6:
			System.out.println(" day-6 saturday");
			break;
		case 7:
			System.out.println("day-7 sunday");
			break;
		default:
			System.out.println("invalid day");
			
		}
	}

}
