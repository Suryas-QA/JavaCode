package Practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CopyFillSingleton 
{
	public static void main(String[] args) 
	{
		List<String> l1=Arrays.asList("j","K");
		System.out.println(l1);
		
		List<String> l2=new ArrayList<>(Arrays.asList("Z","M","N"));
		System.out.println(l2);
		
		Collections.replaceAll(l2, "M", "m");
		System.out.println(l2);

		Collections.sort(l2);
		System.out.println(l2);
		Collections.fill(l2, "Surya");
		System.out.println(l2);
		Collections.copy(l2, l1);
		System.out.println(l1);
		

		
		
	}

}
