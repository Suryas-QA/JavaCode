package Practice;

import java.util.Arrays;

public class ArrayCopy 
{
public static void main(String[] args) 
{
	String [] name = {"Surya","Sara","Pradi"};
	
	System.out.println(Arrays.toString(name));
	
	String [] B=new String [name.length];
	
	for(int i=0;i<name.length;i++)
	{
		B[i]=name[i];
	}
	System.out.println("Input");
	System.out.println(Arrays.toString( name));
	
	System.out.println("Output");
	System.out.println(Arrays.toString(B));
}
}
