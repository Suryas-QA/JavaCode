package module2;
class M13
{
	void login(int a)
	{
		System.out.println("Parent");
	}
}
public class M12 extends M13
{

	void login()
	{
		super.login(100);
		System.out.println("Child");
	}
	public static void main(String[] args) 
	{
		M12 m=new M12();
		m.login();
	}
}

