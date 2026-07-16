package module1;

public class FinalVariable 

{
	final static int b=1; //Global variable
	public static void main(String[] args) 
	{
	 int a=100;
	a=10;
	
		System.out.println(a);
		
		//b=199; local variable
		System.out.println(b);
		System.out.println(HowToUpdate.b);

		
	}


}
