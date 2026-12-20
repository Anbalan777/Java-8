package Generics;

import java.util.ArrayList;
import java.util.List;

interface food
{
	public static final String fnames = "dsd";
	void orders();
}
class parent
{
	String name;
	int age;
	public <T>void  display(T content) {
		System.out.println(content + "sdasmfdjsdfnsknd");
	}
}
class child extends parent implements food
{
	String dept;
	@Override
	public void orders() {
		// TODO Auto-generated method stub
		System.out.println("sds");
	}
	@Override
	
	public <T>void  display(T content) {
		System.out.println(content + "banned");
	}
}
//  upper and lower bound
public class Employee  < T extends parent & food  >{
	T staff =(T) new child();
	T std ;
	  
	Employee( T staff)
	{
		this.staff=staff;
	}
	
	void next()
	{
		System.out.println(staff.name);
		std.display("This is gojo");
	}
	
	public static void main(String[] args)
	{
		Employee<?> c2=new  Employee<child>(new child());
		c2.staff.display("This is Eren");
		c2.staff.display(21);
	}
	
}
// Multi Bound
///<T extends ClassA & InterfaceA & InterfaceB>
