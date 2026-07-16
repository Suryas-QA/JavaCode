package module2;

import java.util.Arrays;

public class ArrayCopyToanother 

{
	public static void main(String[] args) 
	
	{
		int [] rollno=new int[4];// WAP to copy one into another
		rollno[0]=45;
		rollno[1]=11;
		rollno[2]=36;
		rollno[3]=22;
		 
		System.out.println(Arrays.toString(rollno));
		
		int [] B=new int[rollno.length];
		for (int i=0;i<rollno.length;i++)
		{
		B[i] = rollno[i];
		}
		/*B[1] = rollno[1];
		B[2] = rollno[2];
		B[3] = rollno[3];
		*/

		System.out.println("this is your input");
		System.out.println(Arrays.toString(rollno)); 
		
		System.out.println("this is your output");
		System.out.println(Arrays.toString(B)); 

	}

}
