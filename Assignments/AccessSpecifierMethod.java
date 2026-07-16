package Assignments;

public class AccessSpecifierMethod 
{
	public static void mul()
	{
		System.out.println("Public Method: can be accesseble everywhere");
	}
	protected static void div()
	{
		System.out.println("Protected Method: can be accesseble within packege+Subclass");
    }
    static void sub()
	{
		System.out.println("Default: can accessseble within the package");
	}
	private static void add()
	{
		System.out.println("Private: can access within the class");
	}
public static void main(String[] args) 
{
	mul();
	add();
	div();
	sub();
	
}
}
