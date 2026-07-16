package module2;

import java.util.Arrays;

public class ArraySize 

{
	public static void main(String[] args) 
	
	{
		int [] rollno=new int[4];
		rollno[0]=45;
		rollno[1]=11;
		rollno[2]=36;
		rollno[3]=22;
		
		System.out.println(Arrays.toString(rollno)); 
		
		String [] name=new String[4];
		name[0]="Ram";
		name[1]="Surya";
		name[2]="Karuppu";
		name[3]="Ari";
		
		System.out.println(Arrays.toString(name));
		
		char[] initial=new char[4];
		initial[0]='Q';
		initial[1]='A';
		initial[2]='F';
		initial[3]='X';
		
		System.out.println(Arrays.toString(initial));
		
		for(int i=0;i<rollno.length;i++)
		{
		System.out.println("Name is -->" + name[i]+" , Initial is -->" +initial [i]+" & Roll no is -->"+rollno [i]);

		}

	}

}
