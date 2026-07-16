package module2;

import java.util.ArrayList;
import java.util.List;

public class ListProperty2 
{
	public static void main(String[] args) //by doing upcasting we can access parent class property
	{
		List <Integer>l1=new ArrayList<Integer>();//upcasting-implicit
		l1.add(87);
		l1.add(40);
		l1.add(87);
		l1.add(41);
		l1.add(41);
		l1.add(null);
		
		System.out.println(l1);  
		/*indexing
		 * Order of insertion
		 * dublicates acceptable
		 * null is accessable 
		 */

	}

}
