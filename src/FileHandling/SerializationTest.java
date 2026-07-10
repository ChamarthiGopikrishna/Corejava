package FileHandling;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializationTest {
	public static void main(String[] args) throws IOException {
		Customer c1=new Customer(101, "GOPI", 8293461l, 567, 294);
		//System.out.println(c1);
		FileOutputStream fos= new FileOutputStream("C:\\textFile\\customer.txt");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		  oos.writeObject(c1);// write the code
		  oos.close();
		  fos.close();
		  System.out.println("Seralization complete");
	}

}
