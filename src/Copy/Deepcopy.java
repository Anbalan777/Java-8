package Copy;



public class Deepcopy {
	public static void main(String[] args) throws CloneNotSupportedException
	{
		Student  ss1=new Student("Karan", 22, new Dept("Gym","GY23",2323));
		Student ss2=(Student)ss1.clone();
		System.out.println(ss2.dept.ccode);
		System.out.println(ss1.dept.ccode);
	}

}

class Dept implements Cloneable
{
	String Subject;
	String ccode;
	int id;
	
	Dept(String Subject,String ccode,int id)
	{
		this.Subject=Subject;
		this.ccode=ccode;
		this.id=id;
	}
	@Override
	protected Object  clone() throws CloneNotSupportedException
	{
				return super.clone();
	}
}
class Student implements Cloneable
{
	String name;
	int age;
	Dept dept;
	public Student(String name,int age,Dept dept) {
		// TODO Auto-generated constructor stub
		this.age=age;
		this.name=name;
		this.dept=dept;
	}
	@Override
	protected Object  clone() throws CloneNotSupportedException
	{
		Student ss=(Student)super.clone();
		ss.dept=(Dept)ss.dept.clone();
		return  super.clone();
		
	}
	
}