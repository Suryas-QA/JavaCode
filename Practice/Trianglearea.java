package Practice;

import java.util.Scanner;

public class Trianglearea 
{
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		System.out.println("Please enter B");
		double b=s1.nextDouble();
		
		System.out.println("Please enter H");
		double h=s1.nextDouble();
		
		double area = 0.5*b*h;
		System.out.println("Answer :" + area);
		
		s1.close();



				
		
	}

}
