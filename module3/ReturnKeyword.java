package module3;

public class ReturnKeyword 
{
	static int add(int a,int b)
	{
		int sum=a+b;
		return sum;
	}
	static String name()
	{
		return "Automation";
	}
	static String country()
	{
		String c1="Arabia";
		return c1;
	}
	static char grade()
	{
		char english='A';
		return english;
	}
			public static void main(String[] args) 
	{
		System.out.println(add(10,290));
		System.out.println(name());
		System.out.println(country());
		System.out.println(grade());
	}

}
