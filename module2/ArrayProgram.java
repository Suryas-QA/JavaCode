package module2;

import java.util.Arrays;
import java.util.Scanner;
//WAP to accept the human input at run time for array values
public class ArrayProgram 
{
	public static void main(String[] args) 
	{
		try
		{
		Scanner s1=new Scanner(System.in);
		System.out.println("Please enter the ArraySize:");
		int [] rollno=new int[s1.nextInt()];
		
		for(int i=0;i<rollno.length;i++)
		{
			System.out.println("Please enter the value at index-> "+i);
		rollno[i]=s1.nextInt();
		}
	
		System.out.println("This is your Final Array:->");
			System.out.println(Arrays.toString(rollno));
		s1.close();
		}
		catch(NegativeArraySizeException a1)
		{
			System.out.println("The valus souhld be positive");
		}
	}
}
			