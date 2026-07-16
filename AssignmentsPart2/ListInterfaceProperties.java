package AssignmentsPart2;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListInterfaceProperties 
{
	public static void main(String[] args) 
	{
		List <String> l1=new ArrayList<String>();
		
		l1.add("Surya");
		l1.add("Saran");
		l1.add("Soori");
		l1.add("Kari");
		
		System.out.println(l1);
		
		System.out.println(l1.get(2));
        l1.set(0, "Dora");
        System.out.println(l1);
		System.out.println(l1.isEmpty());
		System.out.println(l1.getFirst());
		
		
		System.out.println("Iterating using for each loop");
		for (String s1 : l1)
		{
			System.out.println(s1);
		}
		System.out.println("Iterating using Iterator");
		ListIterator<String> iterator = l1.listIterator();

		System.out.println("Forward iteration:");
		while (iterator.hasNext()) {
		    System.out.println(iterator.next());
		}

		System.out.println("Backward iteration:");
		while (iterator.hasPrevious()) {
		    System.out.println(iterator.previous());
		}
	}

}
