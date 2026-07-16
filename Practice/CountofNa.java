package Practice;

import java.util.Arrays;

public class CountofNa 
{
	
	static int numberOfAlpha=0;
	static int numberOfDigit=0;
	static int numberOfspecial=0;
	static int numberOfWhitespace=0;
	public static void main(String[] args) 
	{
		String a="k n po 2 3 $ % #";
		char [] c1=a.toCharArray();
		
		System.out.println(Arrays.toString(c1));
		
		for(int i=0;i<c1.length;i++)
		{
			boolean b1=Character.isAlphabetic(c1[i]);
			if(b1)
			{
				numberOfAlpha++;
			}
			boolean b2=Character.isDigit(c1[i]);
			if(b2)
			{
				numberOfDigit++;
			}
			boolean b3=Character.isWhitespace(c1[i]);
			if(b3)
			{
				numberOfWhitespace++;
			}
			
		}
		System.out.println("Alpha-->"  + numberOfAlpha);
		System.out.println("Digit-->"  + numberOfDigit);
		System.out.println("Space-->"  + numberOfWhitespace);
		
		numberOfspecial=a.length()-(numberOfAlpha+numberOfDigit+numberOfWhitespace);
		System.out.println("Special-->"  + numberOfspecial);

	}

}
