package Practice;

import java.util.Arrays;

public class ArraySize1 
{
	public static void main(String[] args) 
	{
		int []ID= {1,2,3};
		
		
		System.out.println(Arrays.toString(ID));

		String [] name=new String [3];
		name[0]="Surya";
		name[1]="Saran";
		name[2]="Soori";
		
		System.out.println(Arrays.toString(name));
		
		for(int i=0;i<ID.length;i++)
	    {
		System.out.println("Name is :"+name[i]+ " & ID is :"+ID[i]);	
		}

	}

}
