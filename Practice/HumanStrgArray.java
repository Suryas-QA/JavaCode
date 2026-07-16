package Practice;

import java.util.Arrays;
import java.util.Scanner;

public class HumanStrgArray 
{
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		
		System.out.println("Please enter Array Size");
		
		String [] s2=new String[s1.nextInt()];	
		
		for(int i=0;i<s2.length;i++)
		{
			System.out.println("Please enter the Array values in index");
			s2[i]=s1.next();
		}
		System.out.println("This is your final array");
	System.out.println(Arrays.toString(s2));
	}

}
