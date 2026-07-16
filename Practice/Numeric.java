package Practice;

import java.util.Arrays;

public class Numeric 
{
	
	static int numberOfAlpha = 0;
	static int numberOfDigit = 0;
	static int numberOfSpace = 0;
	static int numberOfSpecial = 0;

		
		public static void main(String[] args) 
		{
			String a="k v no 2 %$#";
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
							numberOfSpace++;
						}
						
			}
			System.out.println("Alpha"+ numberOfAlpha);
			System.out.println("Digit" + numberOfDigit);
			System.out.println("Space"+ numberOfSpace);
			
			 numberOfSpecial=a.length()-(numberOfAlpha+numberOfDigit+numberOfSpace);
		        System.out.println("Countof Sprecial: "+numberOfSpecial);
		        

		
	}

}
