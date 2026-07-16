package Assignments;

import java.util.ArrayList;

public class ArrayListSizeGet 
{
	public static void main(String[] args) 
	{
		ArrayList <Integer>a1=new ArrayList<Integer>();
		a1.add(185);
		a1.add(200);
		a1.add(162);
		a1.add(1);
		a1.add(5);

		System.out.println(a1);
		
	System.out.println(a1.size());
		
		System.out.println(a1.get(2));
		
		for(int e=0;e<a1.size();e++)
		{
			System.out.println(a1.get(e));
		}

	}

}
