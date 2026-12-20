package Comparator;

import java.util.*;
class comparo implements  Comparator<Student>
{

	@Override
	public int compare(Student o1, Student o2) {
		// TODO Auto-generated method stub
		if(o1.age>o2.age) return 1;
		return -1;
	}
}
public class Student  implements Comparable<Student> {
	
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
//		Comparator<Student> s= (i,j)->  i.age<j.age?-1:1;
		
		list.add(new Student("Ram",18,"AIDS"));
		list.add(new Student("Karan",20,"IT"));
		list.add(new Student("Sam",32,"CSE"));
		list.add(new Student("Siva",21,"ECE"));
		list.add(new Student("Athish",15,"CSE"));
		comparo com=new comparo();
		Collections.sort(list,com);
//		Collections.sort(list);list.sort(Comparator.comparing(s -> s.age));
		for(int i=0;i<list.size();i++)System.out.println(list.get(i).name+" "+list.get(i).age);
	
		
		
		
		
	}

	public int compareTo(Student that) {
		// TODO Auto-generated method stub
	
			if(that.age>this.age) return -1;
			return 1;
		
	
	}

}

