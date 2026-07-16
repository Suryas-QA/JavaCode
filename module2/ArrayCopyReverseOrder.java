package module2;

import java.util.Arrays;

public class ArrayCopyReverseOrder 

{
	public static void main(String[] args) 
	
	{
		int [] rollno=new int[4];// WAP to copy one into another in reverse order 1234->4321
		rollno[0]=45;
		rollno[1]=11;
		rollno[2]=36;
		rollno[3]=22;
		
		int [] B=new int[4];
		for(int i=0,j=B.length-1;i<rollno.length;i++,j--)
		{
			B[j]=rollno[i];
		}
		
		System.out.println("This is your input:");
		System.out.println(Arrays.toString(rollno)); 
		
		System.out.println("This is your output:");

		System.out.println(Arrays.toString(B));

	}

}
