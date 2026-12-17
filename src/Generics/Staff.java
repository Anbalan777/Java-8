package Generics;

public class Staff<T> {
		String name;
		 T dept ;
		Staff(String name,T dept)
		{
			this.name=name;
			this.dept=dept;
		}
		public T display()
		{	
			return dept;
		}
}
class Main
{
	public static void main(String[] args)
	{
		Staff sf=new Staff<String>("Ram"," AI&DS");
		sf.display();
	}
}
