package FileHandling;

import java.io.*;
import java.util.*;

public class FileClass {
	
	public static void main(String[] args)
	{
		try
		{
			File f= new File("C:\\Users\\anbalan\\eclipse-workspace\\Java_8\\src\\FileHandling\\FileClass.java");
			Scanner reader=new Scanner(f);
			while(reader.hasNextLine())
			{
				System.out.println(reader.nextLine());
			}
			
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		
		// create file
		
		try
		{
			
			File f=new File("Text.txt");
			if(f.createNewFile())
			{
				System.out.println("File Successfuly created");
			}
			else 
			{
				System.out.println("File already exist");
			}
		}
		catch(Exception e)
		{
			
		}
	}
}
