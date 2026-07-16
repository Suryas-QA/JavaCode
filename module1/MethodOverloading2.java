package module1;
public class MethodOverloading2 

{
	static void login(long mobile)
	{
		System.out.println("Login with mobile");
	}
	static void login (String email)
	{
		System.out.println("Login with email");
	}

	public static void main(String[] args) 
	{
		login("surya");
		login(842546345l);
	}
}
