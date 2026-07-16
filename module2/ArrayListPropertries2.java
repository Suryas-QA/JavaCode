 
package module2;

import java.util.ArrayList;

public class ArrayListPropertries2 
{
	public static void main(String[] args) 
	{
		ArrayList<Integer> a1=new ArrayList<Integer>();//
		a1.add(80);
		a1.add(320);
		a1.add(520);
		a1.add(223);
		a1.add(820);
		a1.add(845);
		
		System.out.println(a1); //indexting-true
		//order of insertion-true
		
		ArrayList<Integer> a2=new ArrayList<Integer>();//
        a2.add(100);
        a2.add(700);
        a2.add(300);
        a2.add(1, 1000);// this will move to 0 index add(int index, collection)
        
        System.out.println(a2);
	    a2.addAll(a1); // this will add both a2 and a1 at combined
	    System.out.println(a2);
	    
	    boolean b5= a1.containsAll(a2);
		System.out.println(b5);
		
	    a2.addAll(0, a1);   //this will move to front which is 0 index 
	    System.out.println(a2); 
	    a2.removeAll(a1); // remove a1 on a2
	    System.out.println("Removeing enteire A1:"+a2); 
	}

}
