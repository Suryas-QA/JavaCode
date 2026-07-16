package Practice;

public class StringReverse 
{
	public static void main(String[] args) 
	{
		String a ="deed";
		String output="";
		
		for(int i=a.length()-1;i>=0;i--)
		{
			char c=a.charAt(i);
			output=output+c;
		}
		System.out.println("Input :"+ a);
		System.out.println("Output :" +output);
		
		if(a.equals(output))
		{
			System.out.println("Yes it is palindrome");

		}
		else
		{
			System.out.println("Not Palindrome");
		}
	}

}
