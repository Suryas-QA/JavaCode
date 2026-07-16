package module2;
abstract class M2
{
	abstract void login(); //50% abstract acheiving
	void add() //exposing
	{
		System.out.println("Exposing real logic"); 
	}
}
public class M1 extends M2
{
	void login() 
	{
		System.out.println("I am not exposing real logic");
	}
	public static void main(String[] args) 
	{
		M1 m1=new M1();
		m1.login();
		m1.add();
	}


}
