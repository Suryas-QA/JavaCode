package module2;

import java.util.Arrays;

public class Stringfunction 
{
	public static void main(String[] args) 
	{
		String a="auto";
		char [] c1=	a.toCharArray();
		//wap TO HOW YOU CAN ITERATE EACH VALUES PRESENT IN THE ARRAY
		
	/*	for(int i=0;i<4;i++)
		{
			System.out.println(c1[i]);
		}
		*/
		for(int i=0;i<c1.length;i++)
		{
			System.out.println(c1[i]);
		}
		
		System.out.println(Arrays.toString(c1));
		
		
	}
}
				