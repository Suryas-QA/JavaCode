package Practice;

public class Matches 
{
	public static void main(String[] args) 
	{
		String a = "Manual  tesing";
		System.out.println(a.matches("M(.*)"));
		System.out.println(a.matches("(.*)g"));
		System.out.println(a.matches("(.*)tes(.*)"));

	}

}
