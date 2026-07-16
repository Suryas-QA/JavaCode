package module1;

public class AmazonProgram 

{
	
	AmazonProgram (int a, double b) //Local variable
	{
		System.out.println("Constructor 1");
		
	}
	
	public static void main(String[] args) 
	
	{
		AmazonProgram m1=new AmazonProgram(54, 3.5);
		AmazonProgram m2=new AmazonProgram(5.4, 35);

		
	}
	
	AmazonProgram (double a,int b)
	
	{
		System.out.println("Constructor 2");
	}

}
