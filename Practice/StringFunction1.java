package Practice;

public class StringFunction1 
{
	public static void main(String[] args) 
	{
		String a="automation ";
		int count=a.length();
		
		System.out.println(a.charAt(4));
		System.out.println(a.trim());
		
		String b="Surya Saran";
		System.out.println(b.contains("Surya"));
		
		System.out.println(b.concat(" R"));
		System.out.println(a.toUpperCase());
		
		String c="BEEP";
		System.out.println(c.toLowerCase());
		
		System.out.println(a.equals(c));
	}

}
