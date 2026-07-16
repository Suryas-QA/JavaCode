package Assignments;

public class Constuctor_chaining 

{
	Constuctor_chaining(int b, long a)
	{
		this("Rama", 80 );
		System.out.println("Statement 1"); 
	}
	
	Constuctor_chaining(String a, int b)
	{
		System.out.println("Statment 2");
	}
	Constuctor_chaining(int a, double b)
	{
		this(80, 812270586);

		System.out.println("Statment 3");
	}
	public static void main(String[] args) 
	
	{
		Constuctor_chaining c1=new Constuctor_chaining(80, 812270586);
		Constuctor_chaining c2=new Constuctor_chaining("Rama", 85);
		Constuctor_chaining c3=new Constuctor_chaining(50, 8.5);
	}
	
}
