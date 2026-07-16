package module2;

import java.util.Arrays;

public class StringArray 
{
	public static void main(String[] args) 
	{
		String a = "My Name Is Surya";
		
		
		String [] s=a.split(" ");
		char [] c1=a.toCharArray();
		
		System.out.println(Arrays.toString(s));

		System.out.println(Arrays.toString(c1));
		
		String [] s2=a.split(" ", 2);
		
		System.out.println(Arrays.toString(s2));

	}

}
