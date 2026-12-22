package FileHandling;

import java.io.*;
import java.util.*;

public class Filehandle {
	
	public static void main(String[] args)
	{
		try
		
		{
			File f=new File("C:\\Users\\anbalan\\eclipse-workspace\\Java_8\\src\\FileHandling\\Data.txt");
			FileWriter fw=new FileWriter(f);
			fw.append("you are not ready for this\n");
			fw.append("you are not ready for this");
			fw.close();
			
			Scanner reader= new Scanner(f);
			while(reader.hasNextLine())
			{
				System.out.println(reader.nextLine());
				
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}

