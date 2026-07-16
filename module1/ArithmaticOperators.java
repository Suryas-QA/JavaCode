package module1;
public class ArithmaticOperators 
{
	public  int java=100;
	protected int python=130;
	int ruby=150;
	private int dotnet=120;
	public static void add()
	{
		int a=100; // local variable
		int b=200;
		int c=b+a;
		System.out.println(c);

	}
	protected static void sub()
	{
		int a=100;// local variable
		int b=200;
		int c=b-a;
		System.out.println(c);
	}
	static void mul()
	{
		int a=100;// local variable
		int b=200;
		int c=b*a;
		System.out.println(c);
	}
	private static void div()
	{
		int a=100;// local variable
		int b=200;
		int c=b/a;
		System.out.println(c);
	}
	static void mod()
	{
		int a=100;// local variable
		int b=200;
		int c=b%a;
		System.out.println(c);
	}
	public static void main(String[] args) 
	{
		ArithmaticOperators a1=new ArithmaticOperators();
		System.out.println( a1.java);
		System.out.println( a1.python);
		System.out.println( a1.dotnet);
		System.out.println(a1.ruby);

		add();
		sub();
		mul();
		div();
		mod();
	}

}
