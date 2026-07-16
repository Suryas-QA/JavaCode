package AssignmentsPart2;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Vector;

public class IteratorListEnumeration 
{
 public static void main(String[] args) 
 {
	 List<String> list=new ArrayList<String>();
	 list.add("Apple");
	 list.add("Banana");
	 list.add("Juice");
	 
	 System.out.println("---Using Iterator---");
	 Iterator<String> i1=list.iterator();
	 while(i1.hasNext())
	 {
		 System.out.println(i1.next());
	 }
	 System.out.println("---Using ListIterator forward---");

	 ListIterator<String> l1= list.listIterator();
	 while(l1.hasNext())
	 {
		 System.out.println(l1.next());
	 }
	 System.out.println("---Backward---");

	 while(l1.hasPrevious())
	 {
		 System.out.println(l1.previous());
	 }
	 
	 System.out.println("Using Enumeration");
	 Vector<String> v1= new Vector<String>();
	 v1.addElement("Surya");
	 v1.addElement("Saran");
	 v1.addElement("Pradi");
	 
Enumeration<String> e1=v1.elements();
while(e1.hasMoreElements())
	{
	System.out.println(e1.nextElement());
	}

}
}
