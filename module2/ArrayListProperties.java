package module2;

import java.util.ArrayList;

public class ArrayListProperties 
{
	public static void main(String[] args) 
	{
		ArrayList <Integer>a1=new ArrayList<Integer>();//
		a1.add(100);
		a1.add(200);
		a1.add(300);
		a1.add(400);
		a1.add(550);
		
		System.out.println(a1);
		
		for(int i=0;i<a1.size();i++)
		{
		System.out.println(a1.get(i));
		}
	
	}

}
