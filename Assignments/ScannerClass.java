package Assignments;

import java.util.Scanner;

public class ScannerClass 
{
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		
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
		s1.close();

	}

}
