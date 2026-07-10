package FileHandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


public class TextFile {
	public static void main1() throws IOException {
		File file=new File("C:\\textFile\\test.txt"); // to provide the path location 
		FileWriter fw=new FileWriter(file); // to write the content in file
		BufferedWriter bw=new BufferedWriter(fw);
		bw.write("GopiKrishna");
	    bw.newLine();
		bw.write("Core Java");
		bw.newLine();
		bw.close();
		fw.close();
		System.out.println("file is a sucessfully created");
	}
	public static void main(String[] args) throws IOException {
		File file =new File("C:\\textFile\\test.txt");
		FileReader fr=new FileReader(file);
		BufferedReader br= new BufferedReader(fr);
		String line=br.readLine();
		while(line!=null) {
			System.out.println(line);
			line=br.readLine();
		}
		br.close();
		fr.close();
	}
}
