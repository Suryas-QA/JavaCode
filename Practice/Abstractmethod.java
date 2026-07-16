package Practice;
abstract class A1
{
	abstract void login();
	abstract void logout();
}
public class Abstractmethod extends A1
{
	void login() {
		System.out.println("Real Logic of login");
	}
	void logout() 
	{
		System.out.println("Real logic of Logout");
	}
	public static void main(String[] args) 
	{
		Abstractmethod a1=new Abstractmethod();
		a1.login();
		a1.logout();
	}

}
