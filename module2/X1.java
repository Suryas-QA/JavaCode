package module2;
abstract class X2 // I am exposing this class
{
	abstract void login(); //I am exposing this method
	abstract void registration();
}
public class X1 extends X2

{
	void login() // I am not exposing the method
	{
		System.out.println("real Logic of login will be here");
	}
	void registration()	
	{
	System.out.println("real Logic of registration will be here");	
	}
	public static void main(String[] args) 
	{
		X1 x1=new X1();
		x1.login();
		x1.registration();
		
	}
}
