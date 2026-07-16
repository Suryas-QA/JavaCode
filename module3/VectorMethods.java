package module3;

import java.util.Enumeration;
import java.util.Vector;

public class VectorMethods 
{
	public static void main(String[] args) 
	{
		Vector<Integer> v1=new Vector<Integer>();//Example program
		v1.addElement(87);
		v1.addElement(54);
		v1.addElement(85);
		v1.addElement(100);
		v1.addElement(55);

		System.out.println(v1);
		/*order of insertion
		 * indexing following
		 */

		Enumeration<Integer>e=v1.elements();
		while(e.hasMoreElements())
		{
			System.out.println(e.nextElement());
		}
		
	}

}
