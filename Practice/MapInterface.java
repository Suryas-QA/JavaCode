package Practice;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class MapInterface 
{
	public static void main(String[] args) 
	{
		HashMap <Integer, String> m1=new HashMap<Integer, String> ();
		m1.put(54, "Surya");
		m1.put(55, "Suri");
		m1.put(56, "Sua");
		System.out.println(m1);

		
		System.out.println("Using Iterator");
        Set<Entry<Integer, String>> s3=m1.entrySet();


		for(Integer i1  : m1.keySet())
		{
			System.out.println(i1);
		}
		for(String s1 : m1.values())
		{
			System.out.println(s1);
		}
		for(Entry<Integer, String> i2: m1.entrySet())
		{
			System.out.println(i2);
		}
Iterator<Entry<Integer,String>> i1=s3.iterator();
while(i1.hasNext())
{
	System.out.println(i1.next());
}
}

}
