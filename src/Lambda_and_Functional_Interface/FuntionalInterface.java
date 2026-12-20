package Lambda_and_Functional_Interface;


interface Myinterface
{
	public void display();
}
public class FuntionalInterface {
	
public static void main(String[] args) {
	
	Myinterface myin=new Myinterface()
			{
				public void display()
				{
					System.out.println("This is functional interface ");
				}
			};
	
			
	// lambda expression
			
	Myinterface my1=() ->System.out.println("This is lambda");
	myin.display();
	my1.display();
	
	
			
}
			

}
