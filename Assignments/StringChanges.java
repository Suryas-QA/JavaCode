package Assignments;

public class StringChanges 
{
	public static void main(String[] args) 
	{
		String a1="Manual";
		System.out.println(a1.replace('M', 'm'));
		
		System.out.println(a1.replaceAll("Manual", "manual"));
		
		String b="Manual  Testing";
		System.out.println(b.matches("M(.*)"));
		
		System.out.println(b.equals("Manual  Testing"));
		
		System.out.println(b.contains("Testing"));
		
		
		
		
	}

}
