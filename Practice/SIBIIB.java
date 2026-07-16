package Practice;

public class SIBIIB 
{
	static
	{
		System.out.println("Method 1");
	}
	static
	{
		System.out.println("Method 2");
	}
	
	{
		System.out.println("Method 3");
	}
	
	SIBIIB()
	{
		System.out.println("Method 4");
	}
	SIBIIB(String a)
	{
		System.out.println("Method 5");
	}
	public static void main(String[] args) 
	{
		new SIBIIB();
		new SIBIIB("Surya");

		
	}

}
