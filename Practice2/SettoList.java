package Practice2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SettoList 
{
	public static void main(String[] args) 
	{
		Set<Integer>s=new HashSet<>(Arrays.asList(10,20,30));
		System.out.println(s);
		
		List<Integer>l=new ArrayList<>((s));
		l.add(10);
		System.out.println(l);
	}

}
