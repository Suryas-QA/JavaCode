package Practice;

import java.util.Arrays;

public class ArrayProgram 
{
	public static void main(String[] args) 
	{
		int [] i1=new int[3];
		i1[0]=45;
		i1[1]=46;
		i1[2]=47;
		
		System.out.println(Arrays.toString(i1));
		
		char [] c1=new char[3];
        c1[0]='N';
        c1[1]='C';
        c1[2]='S';
		System.out.println(Arrays.toString(c1));
		
		for(int i=0;i<i1.length;i++)
		{
		System.out.println("Rollnumber" + i1[i]+  " , Initial  " + c1[i]) ;
		}

	}
	

}
