package Practice;

import java.util.Arrays;

public class Arrayreverse 
{
public static void main(String[] args) 
{
	int [] roll= {12,13,14,15};
	System.out.println(Arrays.toString(roll));
	
	int [] B=new int [4];
	for(int i=0,j=B.length-1;i<roll.length;i++,j--)
	{
    B[j]=roll[i]; 
	}
	System.out.println("This Your input");
	System.out.println(Arrays.toString(roll));
	System.out.println("Output");
	System.out.println(Arrays.toString(B));

}
}
