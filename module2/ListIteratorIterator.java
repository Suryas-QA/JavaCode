package module2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ListIteratorIterator 
{
	public static void main(String[] args) 
	{
		ArrayList<Integer> a1= new ArrayList<Integer>();
		a1.add(180);
		a1.add(100);
		a1.add(200);
		a1.add(300);
		a1.add(142);
		
		System.out.println(a1);
		
		Iterator<Integer> i2=a1.iterator();
		/*hasNext-Boolean
		next-Object
		remove-Object
	*/
		System.out.println("Using Forward Direction");
		while(i2.hasNext())
		{
		System.out.println(i2.next());
		}
		ListIterator<Integer> i3=a1.listIterator();
		System.out.println("Using Forward Direction");

		while(i3.hasNext())
		{
			System.out.println(i3.next());
		}
		System.out.println("Using Backward Direction");

		while(i3.hasPrevious())
		{
			System.out.println(i3.previous());
		}
		
		
	}

}
