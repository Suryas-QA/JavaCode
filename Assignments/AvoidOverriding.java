package Assignments;
class parent
{
	final void method1()
	{
		System.out.println("Method can't be overriden"); 
	}
}
public class AvoidOverriding 
{
	public static void main(String[] args) {
		
	
	parent p1=new parent();
	p1.method1();
	}
	}
