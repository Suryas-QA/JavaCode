package Practice;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ListAndSet 
{
	public static void main(String[] args) 
	{
		List <Integer>l1=new ArrayList<Integer>();
		l1.add(11);
		l1.add(12);
		l1.add(13);
System.out.println(l1);

Set <String>s1=new HashSet<String>();

s1.add("S");
s1.add("U");		
s1.add("R");		
System.out.println(s1);

Set<Character>c1=new HashSet<Character>();
c1.add('C');
c1.add('D');
c1.add('S');
System.out.println(c1);

	}

}
