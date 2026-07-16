package Practice2;

import java.util.ArrayList;
import java.util.Collections;

public class CollectionsProp 
{
	public static void main(String[] args) 
	{
		ArrayList<Integer>a1=new ArrayList<>();
		a1.add(10);
		a1.add(20);
		a1.add(30);
System.out.println(a1);

         
        Collections.sort(a1);
        System.out.println(a1);

        Collections.reverse(a1);
        System.out.println(a1);
        
        System.out.println(Collections.max(a1));
        System.out.println(Collections.min(a1));
        
        Collections.rotate(a1, 2);
        System.out.println(a1);

      

	}

}
