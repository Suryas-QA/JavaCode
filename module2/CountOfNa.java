package module2;

import java.util.Arrays;

public class CountOfNa 
{
	static int numberOfAlpha=0;
	static int numberOfDigit=0;
	static int numberOfSpace=0;
	static int numberOfSpecial=0;

	public static void main(String[] args) 
	{
				
		String a= "k v no 2 %$#";
		
		char [] c=a.toCharArray();
		System.out.println(Arrays.toString(c));
		
		for(int i=0;i<c.length;i++)
		{
			boolean b1=Character.isAlphabetic(c[i]);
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
				numberOfSpace++;
			}
		}
		System.out.println("Count of Alpha:"+numberOfAlpha);
		System.out.println("Count of Digit:"+numberOfDigit);
		System.out.println("Count of Space:"+numberOfSpace);
		
        numberOfSpecial=a.length()-(numberOfAlpha+numberOfDigit+numberOfSpace);
        System.out.println("Countof Sprecial: "+numberOfSpecial);
        
	}

}
