package Practice2;

import java.util.Enumeration;
import java.util.Vector;

public class VectorClassProperty 
{
	public static void main(String[] args) 
	{
		Vector<Integer>v1=new Vector<>();
		v1.addElement(90);
		v1.addElement(80);
		v1.addElement(40);

		System.out.println(v1);		
		
		Enumeration<Integer>e1=v1.elements();
		while(e1.hasMoreElements())
		{
			System.out.println(e1.nextElement());
		}
	}

}
