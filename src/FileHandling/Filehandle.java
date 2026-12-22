package FileHandling;

import java.io.*;
import java.util.*;

public class Filehandle {
	
	public static void main(String[] args)
	{
		try
		
		{
			File f=new File("C:\\Users\\anbalan\\OneDrive\\Documents\\Top 100 Unicor in indai.txt");
			FileWriter fw=new FileWriter("C:\\Users\\anbalan\\OneDrive\\Documents\\Top 100 Unicor in indai.txt");
			fw.write("sdsds");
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

