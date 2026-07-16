package Practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public class ARProgram 
{
	public static void main(String[] args) 
	{
		ArrayList <Integer> a1=new ArrayList <Integer>();
		a1.add(20);
		a1.add(30);
		a1.add(40);
		
		System.out.println(a1);

		System.out.println(Collections.min(a1));
		System.out.println(Collections.max(a1));

		List <Integer> a2=new ArrayList<>(Arrays.asList(50,60,70));
		
		System.out.println(a2);
		a2.addAll(a1);
		System.out.println(a2);
		
		a2.addAll(0, a1);
		System.out.println(a2);
		
		a2.removeAll(a1);
		System.out.println(a2);
		
		boolean b1=a2.contains(60);
		System.out.println(b1);
		
	} 
	

}
