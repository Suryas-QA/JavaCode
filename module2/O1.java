package module2;
abstract class O2
{                            //SLA - Service level agreement
	abstract void method1();//Yes exposing 67 % hiding
	abstract void method2();//Yes exposing
	void login()//Yes exposing
	{
		System.out.println("Login Real Logic-I am exposing");
	}
}
public class O1 extends O2
{
	public static void main(String[] args) 
	{
		
	}
	void method1()  //not exposing	{
	{
		System.out.println("Real Logic 1");
	}

	void method2() //not exposing
	{
		System.out.println("Real Logic 2");
	}
}			