  package module3;

import java.util.Enumeration;
import java.util.Vector;

public class VectorMethods2 
{
	public static void main(String[] args) 
	{
		Vector<Character> v1=new Vector <Character>();
		v1.addElement('M');
		v1.addElement('X');
		v1.addElement('K');
		v1.addElement('G');
		v1.addElement('S');

		System.out.println(v1);
		/*order of insertion
		 *hasmorelements-boolean
		 *next element - object
		 */
        Enumeration<Character> e=v1.elements();
		while(e.hasMoreElements())
		{
			System.out.println(e.nextElement());
		}
		
	}

}
