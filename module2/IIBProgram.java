package module2;

public class IIBProgram
{
	  static              //SIB
	{
		System.out.println("Static  Initilization Block ");
	}
	  static              //SIB
		{
			System.out.println("Static  Initilization Block 2");
		}
	{ //IIB
		System.out.println("Instance  Initilization Block");
	}
	{ //IIB
		System.out.println("Instance  Initilization Block 2");
	}
	IIBProgram()
	{
		System.out.println("Constructor");
	}
	IIBProgram(int a)
	{
		System.out.println("Constructor 2");
	}
	public static void main(String[] args) throws InterruptedException   //MAIN METHOD
	{
		System.out.println("Main Method");
		Thread.sleep(2500);
		new IIBProgram(); // object for IIB so both classes are called
		Thread.sleep(2500);

		new IIBProgram(100);

	}
}
		