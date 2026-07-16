package module2;

abstract class F2
{
	abstract void method(); //Abstract method Exposing it
}
public class F1 extends F2

{
	
	void method() // Here you will be hiding the real logic
	{
		System.out.println("Test Case 1 Running"); 
		
	}
	public static void main(String[] args) 
	
	{
		F1 f1=new F1();
		f1.method();
		
	} 
	
	

}
