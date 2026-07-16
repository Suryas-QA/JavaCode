package Practice;

import java.util.Collections;

public class ArrayMinMax 
{
	public static void main(String[] args) 
	{
		int [] number= {20,30,40,50};
		
		int max= number[0];
		int min= number[0];
		
		for(int a=1;a<number.length;a++)
		{
			if(number[a]>max)
			{
				max=number[a];
			}
			if(number[a]<min)
			{
				min=number[a];
			}
		}
		 System.out.println("Maximum value: " + max);
	        System.out.println("Minimum value: " + min);
	}

}
