package Practice2;

public class FinallyBlock 
{
	public static void main(String[] args) 
	{
		try
		{
			int a=2/1;
			System.out.println(a);
		}
		catch (ArithmeticException a1)
		{
			System.out.println("This will execute whne the expception comes");
		}
		finally
		{
			System.out.println("Any common task");
		}
		
		
	}

}
