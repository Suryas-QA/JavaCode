package Assignments;

public class AccessSpecifier 
{
	public static String name="Dog";// Public can access at anywhere
	public static void D1() // Default can access only within the package
	
	{
		System.out.println("Name:"+name);
		
	}

	public static void main(String[] args) 
	{
       System.out.println(name);		
	}

}
