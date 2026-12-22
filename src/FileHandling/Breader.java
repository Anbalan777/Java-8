package FileHandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.Buffer;

public class Breader {
	public static void main(String[] args)
	{
		try
		{
			
			File file= new File("https://jobs.iqvia.com/en/jobs/R1585023-0");
			FileReader fr=new FileReader("C:\\Users\\anbalan\\eclipse-workspace\\Java_8\\src\\FileHandling\\Data.txt");
			FileWriter fw=new FileWriter("C:\\Users\\anbalan\\eclipse-workspace\\Java_8\\src\\FileHandling\\Data.txt",true);
			BufferedReader bw =new BufferedReader(fr);
			BufferedWriter wr=new BufferedWriter(fw);
			wr.write("	1FileRe123ader fr=new FileReader(\"C:\\\\Users\\\\anbalan\\\\eclipse-workspace\\\\Java_8\\\\src\\\\FileHandling\\\\Data.txt\");");
			wr.newLine();
		
			wr.close();
			String data;
			while((data=bw.readLine()) !=null)
			{
				System.out.println(data);
			}
			wr.close();
		}
		catch(Exception e)
		{
			System.out.println("sd");
		}
	}

}
