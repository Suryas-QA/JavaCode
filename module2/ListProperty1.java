package module2;

import java.util.ArrayList;
import java.util.List;

public class ListProperty1 
{
	public static void main(String[] args) //by doing upcasting we can access parent class property
	{
		List l1=new ArrayList();//upcasting-implicit
		l1.add(87);
		l1.add("Ramu");
		l1.add(87);
		l1.add('M');
		l1.add(false);
		
		System.out.println(l1);
		/*indexing
		 * Order of insertion
		 * 
		 * 
		 */

	}

}
