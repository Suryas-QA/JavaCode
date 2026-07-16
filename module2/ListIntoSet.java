package module2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class ListIntoSet 
{
	public static void main(String[] args) 
	{
		ArrayList<Integer> a1=new ArrayList<Integer>();
		a1.add(20);//in list we can store duplicates
		a1.add(30);// list will follow indexing
		a1.add(40);
		a1.add(40);
		a1.add(50);
		a1.add(60);

		System.out.println("This is your list"+a1);
		
		Set <Integer> s1=new HashSet<Integer>(a1); //if we need unique values at that time we need to convert into set
		System.out.println("This is your set"+s1);//it will not follow indexing
		
	}

}
