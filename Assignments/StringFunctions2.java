package Assignments;
public class StringFunctions2
{
	public static void main(String[] args) 
	{
		String s1="Manual";
		System.out.println(s1.replace('M', 'm'));
		
		String s2="Manual Testing";
			System.out.println(s2.replace("Manual", "Automation"));
		//replace all capital letters
		System.out.println(s1.replaceAll("[A-Z]", "manual"));
		
		//replace all smaller letters
		System.out.println(s1.replaceAll("[a-z]", ""));
		//replace all numerics
		String s3="K V NO 21";

		System.out.println(s3.replaceAll("[0-9]", "---"));

	}
}
			