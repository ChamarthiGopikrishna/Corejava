package FileHandling;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeSerialization {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		FileInputStream fos=new FileInputStream("C:\\textFile\\customer.txt");
		ObjectInputStream oot=new ObjectInputStream(fos);
		Object obj=oot.readObject();
		oot.close();
		fos.close();
		System.out.println("byte code convert into object code"+obj);
	}

}
