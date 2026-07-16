package Practice;
interface AA
{
	void login();
}
abstract class B1 implements AA
{
	abstract void logout();
	
	static void method1()
	{
		System.out.println("I am exposing the logic");
	}
}
public class Inheritance extends B1
{
	public void login() 
	{
		System.out.println("Login real logic");
	}
	void logout() 
	{
		System.out.println("Logout real logic");
	}
	public static void main(String[] args) 
	{
		Inheritance i1=new Inheritance();
		i1.login();
		i1.logout();
		method1();
	}

}
