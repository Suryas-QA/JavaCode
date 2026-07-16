package module2;

class J3
{
	J3(String a , char b)
	{
		System.out.println("Constructor 1"); 
	}
}
class J2 extends J3
{
	J2(int a)
	{
		super("Surya", 'Z');
        System.out.println("Constructor 2"); 
	}
}
public class J1 extends J2
{
	J1()
	{
		super(100);
		System.out.println("Constructor 3"); 
	}
	public static void main(String[] args) 
	{
		new J1();
 	} 
	

}
