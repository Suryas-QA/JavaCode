package module2;

import java.util.ArrayList;

public class ArrayListPropertriesRemove 
{
	public static void main(String[] args) 
	{
		ArrayList<Integer> a1=new ArrayList<Integer>();
		a1.add(100);
		a1.add(123);
		a1.add(90);
		a1.add(523);
		a1.add(160);
	
		System.out.println(a1); 
	
		ArrayList<String> a2=new ArrayList<String>();
		
		a2.add("Surya");
		a2.add("Sara");
		a2.add("Karuppu");
		a2.add("Ari");
		a2.add("Soori");
		
		a2.remove("Karuppu");
		System.out.println(a2);
		a2.remove(3);
		
		System.out.println(a2);
        
		
		boolean b2=a1.equals(a2); // checking whether  the values are present on a1 and a2
		System.out.println(b2);
		
		boolean b3=a1.contains(523);
		System.out.println(b3);
		
		boolean b5= a1.containsAll(a2);
		System.out.println(b5);

		boolean b4=a1.isEmpty();
		System.out.println(b4);		 
		
		
		a1.clear();

	}

}
