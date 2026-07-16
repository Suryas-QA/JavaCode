package Practice;

public class PalindromeProgram 
{
	public static void main(String[] args) 
	{
		String s="mom";
		String output="";
		
		for(int i=s.length()-1;i>=0;i--)
		{
			char c= s.charAt(i);
			output=output+c;
		}
		System.out.println("Input :" +s);
		System.out.println("output :" + output);
		if(s.equals(output))
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not Palindrome");
		}

	}

}
