package Assignments;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ScannerTryCatch 
{
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		try {
		System.out.println("Enter Your Name: ");
		String name=s1.next();
		
		System.out.println("Enter Your Age: ");
		int age=s1.nextInt();
		
		System.out.println("Are You A Student? (True/False): ");
		boolean isStudent=s1.nextBoolean();
		
		
		System.out.println("---Your Details---");
		System.out.println("Name:"+ name);
		System.out.println("Age:"+ age);
		System.out.println("Student:"+isStudent);
		
		}
		catch (InputMismatchException e)
		{
			System.out.println("----Wrong Input Entered!---");
			System.out.println("Please enter correct detials.");

		}
		finally
		{
			System.out.println("Thank you! Your program Finished.");
			s1.close();

		}
		
		

	}

}
