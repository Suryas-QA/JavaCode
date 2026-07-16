package module2;
interface D1
{
	void method1(); //Abstract method
}
interface D2
{
	void method2();
}
public class ChildClass1 implements D1, D2 // multiple level inheritance

{
	public void method2() 
	{
		
	}
	public void method1() 
	{
		
	}
}
