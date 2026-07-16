package Practice;

import java.util.Arrays;

public class CountOfNumeric 
{
	static int numberOfDigit=0;
	static int numberOfWhitespace=0;
	static int numberOfAlpha=0;
	static int numberOfspecial=0;

	public static void main(String[] args) 
	{
		String s="s u ry 1 @$%";
		char[] c=s.toCharArray();
		
		System.out.println(Arrays.toString(c));
		
		for(int i=0;i<c.length;i++)
		{
			boolean b1= Character.isAlphabetic(c[i]);
			if(b1)
			{
				numberOfAlpha++;
			}
			boolean b2=Character.isDigit(c[i]);
					if(b2)
					{
				numberOfDigit++;
					}
					
					boolean b3=Character.isWhitespace(c[i]);
					if(b3)
					{
						numberOfWhitespace++;
					}
					
					System.out.println("Count of Alpha:"+ numberOfAlpha);
					System.out.println("Count of Digit:"+numberOfDigit);
					System.out.println("Count of Whitespace:"+numberOfWhitespace);
					numberOfspecial=s.length()-(numberOfAlpha+numberOfDigit+numberOfWhitespace);
					System.out.println("Count of special:"+numberOfspecial);
					


		}
		
	}

}
