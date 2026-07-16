package Practice2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ListtoSet 
{
	public static void main(String[] args) 
	{
		List<Integer> l=new ArrayList <>(Arrays.asList(10,20,20,30));
		System.out.println(l);
		
		
		Set<Integer>s=new HashSet<>(l);
		System.out.println(s);
	}

}
