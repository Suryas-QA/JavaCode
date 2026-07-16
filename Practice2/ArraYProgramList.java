package Practice2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ArraYProgramList 
{
	public static void main(String[] args) 
	{
		ArrayList<Integer> a1=new ArrayList <>();
		a1.add(10);
		a1.add(20);
		a1.add(30);
		
		System.out.println(a1);
		
		Iterator <Integer> i1=a1.iterator();
		System.out.println("Iteration using Iterator");
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
		
		ListIterator <Integer> l2=a1.listIterator();
		
		System.out.println("Forward Iteration using ListIterator ");
		
		while(l2.hasNext())
		{
			System.out.println(l2.next());
		}
		System.out.println("Backward Iteration using ListIterator ");


		while(l2.hasPrevious())
		{
			System.out.println(l2.previous());
		}
		


	}

}
