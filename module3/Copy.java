package module3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Copy 
{
	public static void main(String[] args) 
	{
		List<String> source= Arrays.asList("Java", "Python", "C++");
		List<String> destination= new ArrayList<>(Arrays.asList("A","B","C"));
		
		Collections.copy(destination, source);
		
		System.out.println("Destination after copy:"+destination);

		Collections.singleton("Surya");
	}

}
