package module2;

public class StringProgram 
{
	public static void main(String[] args) 
	{
		String s1="Manual";
		System.out.println(s1.replace('M', 'm'));
		String s2="Manual testing";
		System.out.println(s2.replace("Manual", "Automation"));
		
		System.out.println(s1.replaceAll("[A-Z]", ""));// it will replace Capitel letters
		System.out.println(s1.replaceAll("[a-z]", ""));//it will replace or delete the smaller letters
        
		String s3="K V 3 NO 2";
		System.out.println(s3.replaceAll("[0-9]", "---")); // it will replace numerics
	}

}
