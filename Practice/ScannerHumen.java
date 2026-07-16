package Practice;

import java.util.Scanner;

public class ScannerHumen 
{
	public static void main(String[] args) 
	{
		Scanner s1 = new Scanner(System.in);
		System.out.println("Please enter B value");
		int i1=s1.nextInt();
		
		System.out.println("Please enter  C value");
		int i2=s1.nextInt();
		
		int sum = i1+i2;
		
		System.out.println("Here is your total sum :" +sum);
	}

		
		

}
