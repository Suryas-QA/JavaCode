package Practice;

import java.util.Scanner;

public class SwitchCase 
{
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner ();
		int 
		switch(s1.nextInt())
		{
		case 1: System.out.println("Open Chrome");
		break;
		case 2:System.out.println("Open Operamini");
		break;
		case 3: System.out.println("Open FireFox");
		break;
		
		default: System.out.println("Your selection is wrong");
		}
		
	}

}
