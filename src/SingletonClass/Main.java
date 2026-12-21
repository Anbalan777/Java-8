package SingletonClass;

import java.util.Scanner;

class singletond
{
	private singletond()
	{
		System.out.println("This is singleton class constructor"); 
		
	}
	static singletond obj;
	public static  singletond createobj()
	{
		
		
		
		if(obj==null)
		{
			obj=new singletond();
		}
		return obj;
	}
}
public class Main {
	
	public static void main(String[] args)
	{
		singletond sg=singletond.createobj();
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
	}

}
