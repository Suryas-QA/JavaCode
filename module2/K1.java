package module2;


class K3 // this classes are  not located on the package explorer and it is also possible
{
	static void method()
	{
		System.out.println("A Method Output"); 
	}
}
class K2 extends K3 // multi level inheritance
{
	static void Method()
	{
		System.out.println("B Method Output"); 
	}
}
public class K1 extends K2
{
	static void Method()
	{
		System.out.println("C Method Output"); 
	}
	public static void main(String[] args) 
	{
		
	} 


}
