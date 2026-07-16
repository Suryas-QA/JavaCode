package Practice;
class J3
{
	J3(String a, String b)
	{
		System.out.println("Method1");
	}
}
class J2 extends J3
{
	J2(int a, int b)
	{
		super("Surya","A");
		System.out.println("Method2");
	}
}
public class J1 extends J2
{
	J1()
	{
		super(100,100);
		System.out.println("Method3");
	}
	public static void main(String[] args) 
	{
		new J1();
		
	}

}
