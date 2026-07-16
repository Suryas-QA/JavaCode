package module2;

import java.util.Arrays;

public class StringFuctionArray 
{
	public static void main(String[] args) 
	
	{
		String a="auto";
		char [] c1=a.toCharArray();
		//WAP to show how you can iterate each values present in the Array
		for(int i=0;i<c1.length;i++)
		{
			System.out.println(c1[i]); 	
		}
		System.out.println(Arrays.toString(c1));
	}

}
