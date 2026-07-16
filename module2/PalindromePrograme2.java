package module2;
public class PalindromePrograme2 
{
	public static void main(String[] args) 
	{
		String a="deed";
		String output="";//empty
		
		for(int i=a.length()-1;i>=0;i--)
		{
			char c1=	a.charAt(i);
			output=output+c1;
		}
		System.out.println("Input is ->"+a);
		System.out.println("Output is->"+output);
	//	boolean b5=	a.equals(output);
	//	if(a.equals(output)==true)
	//	if(b5==true)
	//	if(b5)

		if(a.equals(output))
		{
			System.out.println("Yes, it is Palindrome");
		}
		else
		{
			System.out.println("No it is not Palindrome");
		}
		
	}
}