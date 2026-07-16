package module2;
abstract class Q2 
{
	abstract void login(); //33% abstract achieve
	void add() //exposing
	{
		System.out.println("Exposing real logic"); 
	}
	static void method1()
	{
		System.out.println("Exposing real logic"); 
	}	
}
public class Q1 extends Q2
{
	public static void main(String[] args) 	
	{
		
	}
	void login() 
	{
		System.out.println("I am not exposing real logic");
	}
}
