package module1;

public class ArithmaticOperators2 

{
	static int a=100; //global variable
	static int b=200;//global variable
	static short c;
	static void add()
	
	{
		int a=100; // local variable
		int b=200;
		int c=b+a;
		System.out.println(c);
	}
	
	static void sub()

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
	
	static void div()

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
		add();
		sub();
		mul();
		div();
		mod();
		System.out.println(ArithmaticOperators2.a);
		
	}

}
