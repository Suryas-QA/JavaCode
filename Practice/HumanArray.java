package Practice;

import java.util.Arrays;
import java.util.Scanner;

public class HumanArray 
{
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		System.out.println("Please enter array Size");
		int [] i1=new int [s1.nextInt()];
		
		for (int i=0;i<i1.length;i++)
		{
			System.out.println("Please enter the value at index");
			i1[i]=s1.nextInt();
		}
		
		System.out.println("This is your final array");
		System.out.println(Arrays.toString(i1));
		
	}

}
