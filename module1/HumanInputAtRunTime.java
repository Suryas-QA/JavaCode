package module1;

import java.util.Scanner;

public class HumanInputAtRunTime 
{
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in); //blue color global color  system.in input, out means output
		
       String name= s1.next();
       int age= s1.nextInt ();
       float f1= s1.nextFloat();
       double d1=s1.nextDouble();
       boolean b1=s1.nextBoolean();
       byte b2=  s1.nextByte();
       short s3=s1. nextShort();
       long l1=s1. nextLong();
       s1.close();
       
       
       
	}

}
