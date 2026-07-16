package Practice;

import java.util.Scanner;

public class ScannerHumen2 
{
	public static void main(String[] args) 
	{
		System.out.println("Please A values");
		Scanner s1 = new Scanner(System.in);
		
		int a= s1.nextInt();
		
		System.out.println("Please B values");
		int b=s1.nextInt();
		
		int c=a+b;
		
		System.out.println("Sum:"+c);
		s1.close();
		

		
		
		
	}

}
