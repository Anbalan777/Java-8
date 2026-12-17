package Generics;

import java.util.ArrayList;
import java.util.List;


class parent
{
	String name;
	int age;
	public void  display() {
		System.out.println("sdasmfdjsdfnsknd");
	}
}
class child extends parent
{
	String dept;
	@Override
	public
	void display()
	{
		System.out.println("This is the display");
	}
}
//  upper and lower bound
public class Employee  < T extends parent >{
	T staff =(T) new child();
	T std ;
	  
	
	void next()
	{
		System.out.println(staff.name);
		std.display();
	}
	
	public static void main(String[] args)
	{
		Employee<parent> c2=new  Employee<parent>();
		c2.staff.display();
	}
	
}
