package Practice;


import java.util.ArrayList;
public class ArraySize 
{
	public static void main(String[] args) 
	{
		ArrayList a1=new ArrayList();
		a1.add(60);
		a1.add("Surya");
		a1.add('C');

		System.out.println(a1);
		
		for (int i=0; i<a1.size();i++)
		{
			System.out.println(a1.get(i));
		}
		
		
	}

}
