package module1;


public class MethodClass 

{
	public static void login()
  {
	  System.out.println("Method 1");
	  logout();
}
	public static void logout()
	{
		  System.out.println("Method 2");
	}
	public static void fetchingvalue()
	{
		System.out.println("Method 3");
	}  
	public static void addition()
	{	
		System.out.println("Method 4");
		fetchingvalue();
	}
	public static void main(String[] args) 
	{
		System.out.println("Method 5");
		login();
		logout();
		fetchingvalue();
		addition();
	}
}

