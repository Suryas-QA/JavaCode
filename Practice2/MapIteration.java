package Practice2;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapIteration 
{
	public static void main(String[] args) 
	{
		Map<Integer, String>m1=new HashMap<>();
		m1.put(10, "Surya");
		m1.put(20, "Sara");
		m1.put(30, "Sua");
		System.out.println(m1);

		System.out.println("Iterating using Keyset");
		for(Integer i1 : m1.keySet())
		{
			System.out.println(i1);
		}
		System.out.println("Iterating using Values");

		for(String i2 : m1.values())
		{
			System.out.println(i2);
		}
		System.out.println("Iterating using Entryset");

		for(Entry<Integer,String> i3 : m1.entrySet())
		{
			System.out.println(i3);
		}
		
		Set <Entry<Integer,String>>s3=m1.entrySet();
		System.out.println("Iterating using Iterator");
		Iterator<Entry<Integer,String>>i1=s3.iterator();
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}

	}

}
