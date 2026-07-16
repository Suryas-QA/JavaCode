package module1;
public class MethodOverloading3 

{
	static void add(int a, int b)
	{
		System.out.println("Method 1");
	}
	static void add( double c, int d)
	{
		System.out.println("Method 2");
	}
	static void add (int e, double f)
	{
		System.out.println("Method 3");
	}
	static void add (double a, double b)
	{
		System.out.println("Method 4");
	}
	MethodOverloading3()
	{
		System.out.println("constructor");
	}
	public static void main(String[] args) 
	{
		System.out.println("Main method");
		add(10,20);
		add(2.1, 10);
		add(30, 3.2);
		add(4.22,6.44);
		MethodOverloading3 m1=new MethodOverloading3();
	}
}

