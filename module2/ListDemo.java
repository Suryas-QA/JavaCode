package module2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListDemo 
{
	public static void main(String[] args) 
	{
		List<String>l1=new ArrayList<String>();
		l1.add("Java");
		l1.add("Java");
		l1.add("Python");
System.out.println(Collections.frequency(l1, "Java"));
	}

}
