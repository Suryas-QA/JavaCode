package module1;

import java.util.Scanner;

public class AreaOfTriangle 

{
public static void main(String[] args) 

{
	Scanner s1=new Scanner(System.in);
	
	System.out.println("Please enter the value B:");
	double b=s1.nextDouble();
	
	System.out.println("Please enter the value H:");
	double h=s1.nextDouble();
	
	System.out.println("Area of the triangle is:");
	double area=0.5*b*h;
	
	System.out.println(area);
	s1.close();
	

}
}
