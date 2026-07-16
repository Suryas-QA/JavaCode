package module1;
public class MethodOverloading 

{
	static void login ( long mobile)
	{
		System.out.println("Login with mobile no");	
	}
	
	static void login (String email)
	{
		System.out.println("Login with email ID");	
	}
	public static void main(String[] args) 
	{
		login("suryashri30@.com");
		login (8122705739l);
	}


}
