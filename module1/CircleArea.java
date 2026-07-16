package module1;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.URL;

public class CircleArea 

{
	public static void main(String[] args) throws MalformedURLException, FileNotFoundException 
	
	{
		int r=100;
		double area= Math.PI*r*r;
		double circumference=2*Math.PI*r;
		
		System.out.println(area);
		System.out.println(circumference); 
		
		URL i1=new URL("https://www.google.com");
		FileInputStream fs=new FileInputStream("C:\\Users\\surya\\eclipse-workspace\\Automation_Java_testing\\Suryas.xlsx");

		
	}

}
