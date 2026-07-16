package Assignments;
abstract class F1
{
	abstract void login();
	void add()
	{
		System.out.println("I am exposing the logic");
	}
}
public class AbstractClass extends F1
{
     public static void main(String[] args) 
     {
    	 AbstractClass a1=new AbstractClass();
    	 a1.add();
    	 a1.login();
		
	}
	void login() 
	{
     System.out.println("Real logic");		
	}

}
