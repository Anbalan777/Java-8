package Reflection;

public class Student {
	String name;
	int age;
	
	public Student (String name,int age)
	{
		this.name=name;
		this.age=age;
	}
	void display()
	{
		System.out.println(name);
		System.out.println(age);
		
	}
	public void setter(String name,int age)
	{
		this.name=name;
		this.age=age;
	}

}
