package Copy;

public class ShallowCopy{
	
	
		public static void main(String[] args) throws CloneNotSupportedException
		{
			Studnet s1=new Studnet("Ram",12,"SIX");
			Studnet s=(Studnet)s1.clone();
			System.out.println(s.name);
}
}
class Studnet implements Cloneable
{
	String name;
	int age;
	String dept;
	public Studnet(String name,int age,String dept) {
		// TODO Auto-generated constructor stub
		this.age=age;
		this.name=name;
		this.dept=dept;
	}
	@Override
	public Object  clone() throws CloneNotSupportedException
	{
		return super.clone();
		
	}
	
}

