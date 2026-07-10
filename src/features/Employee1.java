package features;

public class Employee1  implements TeamLead,manger{


@Override
public void company() {
	manger.super.company();
}

public static void main(String[] args) {
	Employee1 ee=new Employee1();
	//System.out.println(ee.company());
	//System.out.println(ee.role());
	System.out.println(TeamLead.Location());
	System.out.println(manger.Location());
	
}

@Override
public String role() {
	// TODO Auto-generated method stub
	return null;
}
}

