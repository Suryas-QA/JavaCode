package module3;

public class ExceptionProgram 
{
	public static void main(String[] args) 
	{
		try  // by using try and catch so that program will not terminate
		{
			int a=1/5;
			System.out.println(a);
		}
		catch(ArithmeticException a1)
		{
			System.out.println("This will execute when exception comes");
		}
		finally
		{
			System.out.println("  ANy Common task");
		}
		
	/*	System.out.println("Start of the switch case");
		
		
		
		System.out.println("End of the switch case");
*/
	}

}
