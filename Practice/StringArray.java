package Practice;

import java.util.Arrays;

public class StringArray 
{
	public static void main(String[] args) 
	{
		String a ="Surya";
		
		char [] c=a.toCharArray();
		
		for(int i=0;i<5;i++)
		{
			System.out.println(c[i]);
		}
		
		System.out.println(Arrays.toString(c));
		
	}

}
