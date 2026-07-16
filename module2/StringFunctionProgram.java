 package module2;

import java.util.Arrays;

public class StringFunctionProgram 
{
	public static void main(String[] args) 
	{
		String a="my name is Ram";// 0 1 2 3 
		
		String [] answer =a.split(" ",2);
		char [] c1=a.toCharArray();
		
		System.out.println(Arrays.toString(answer)); 
		System.out.println(Arrays.toString(c1));
		
		 String [] answer2=        a.split(" ", 3);
	     System.out.println(Arrays.toString(answer2));   
	}

}
