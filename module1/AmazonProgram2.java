package module1;
public class AmazonProgram2 
{
	AmazonProgram2(String name,int a,int  b,int c,boolean d,char z)//local variables
	{
		this("Automation Batch 69");//This calling statement
		System.out.println("COnstcutor 4");
	}
	AmazonProgram2(String name)//local variables
	{
		this(45,9.3);
		System.out.println("COnstcutor 3");
	}
	AmazonProgram2(int a,double b)//local variables
	{
		this(58.2, 2);
		System.out.println("COnstcutor 1");
	}
	AmazonProgram2(double a,int b)//local variables
	{
		this();

		System.out.println("COnstcutor 2");
	}
	AmazonProgram2()
	{
		System.out.println("Constructor 10");
	}
	public static void main(String[] args)
	{
		new AmazonProgram2("Banana",10,20,30,true,'A');
		new AmazonProgram2(45,6.3);
		new AmazonProgram2(45.8,6);
		new AmazonProgram2("Apple");
		
	
	}
	
}
