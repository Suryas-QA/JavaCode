package Assignments;

import java.util.Arrays;

public class StringArray 
{
	public static void main(String[] args) 
	{
		String a="Surya";
		char[] c1=a.toCharArray();

		for(int i=0;i<a.length();i++)
		{
			System.out.println(c1[i]);
		}
		System.out.println(Arrays.toString(c1));
	}

}
