package Comparator;

import java.util.*;

public class Student {
	
	String name;
	int age;
	String  dept;
	public Student(String name,int age,String dept) {
		// TODO Auto-generated constructor stub
		this.age=age;
		this.name=name;
		this.dept=dept;
	}
	
	public static void main(String[] args)
	{
		List <Student> list= new ArrayList<>();
		Comparator<Student> com= new Comparator<Student>() {
			public int compare(Student s1,Student s2)
			{
				if(s1.age<s2.age) return -1;
				return 1;
			}
			
		};
		
		list.add(new Student("Ram",18,"AIDS"));
		list.add(new Student("Karan",20,"IT"));
		list.add(new Student("Sam",32,"CSE"));
		list.add(new Student("Siva",21,"ECE"));
		list.add(new Student("Athish",15,"CSE"));
		
		Collections.sort(list,com);
		for(int i=0;i<list.size();i++)System.out.println(list.get(i).name+" "+list.get(i).age);
	
		
		
		
		
	}

}

