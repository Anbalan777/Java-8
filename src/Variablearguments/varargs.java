package Variablearguments;

public class varargs {


	static int[] values(int... vals)
	{
	
		return vals;
	}
	public static void main(String[] args)
	{
		int arrr[]=values(1,2,23,4,34,4,5,6);
		for(int i=0;i<arrr.length;i++)
		{
			System.out.println(arrr[i]+" ");
		}
	}

}
