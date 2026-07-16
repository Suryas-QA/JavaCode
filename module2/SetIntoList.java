package module2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetIntoList 
{
	public static void main(String[] args) 
	{
		Set<String> s1=new HashSet<String>();
		s1.add("Surya");//set doesn't store duplicates
		s1.add("Surya");
		s1.add("Karuppu");
		s1.add("Saran");
		System.out.println(s1);
		
		 List <String> l1=new ArrayList<String>(s1);
		l1.add("Surya");//list will store duplicates
        System.out.println(l1);
		
	}

}
