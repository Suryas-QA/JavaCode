package Practice;

public class StringProgram 
{
	public static void main(String[] args) 
	{
		String a="Automation";
		System.out.println(a.replace('A', 'a'));
		System.out.println(a.replaceAll("[a-z]", ""));
		
		String b="Kh ch 2 4";
		System.out.println(b.replaceAll("[0-9]", "---"));
		
	} 

}
