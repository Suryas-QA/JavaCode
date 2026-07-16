package Practice2;

import java.util.HashMap;
import java.util.Map;

public class MapInterface 
{
	public static void main(String[] args) 
	{
		Map<Integer, String>m1=new HashMap<>();
	    m1.put(90, "Surya");
	    m1.put(100, "Saran");
	    
	    System.out.println(m1);
	    
	    System.out.println(m1.size());
	    
	    m1.putIfAbsent(85, "Soori");
	    System.out.println(m1);

	    m1.replace(90, "Surya", "Arya");
	    System.out.println(m1);
        m1.remove(100, "Saran");
	    System.out.println(m1);

	    System.out.println(m1.containsValue("Soori"));
	   

	}

}
