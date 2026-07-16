package module3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReplaceAllList 
{
	public static void main(String[] args) 
	{
		List<String> list=new ArrayList<>(Arrays.asList("Java", "Python","C++"));
		Collections.replaceAll(list, "Java", "Kotlin");
		
		System.out.println(list);
		
	}

}
