package module1;

import java.util.Scanner;

public class WhatsYourName 
{
	public static void main(String[] args)
	{
	
	for (int i=0;i<1;i++)
	{
		Scanner s1=new Scanner(System.in);
		System.out.println("What's your name?");
		String name = s1.next();
	
		System.out.println("What's your roll no"); 
		int rollno= s1.nextInt();
		
		System.out.println("Enter Initial:");
		char c1=s1.next().charAt(0);
		System.out.println("Your Program done");

	
	}

}
}
