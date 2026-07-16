package module3;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapInterface2 
{
	public static void main(String[] args) 
	{          
          Map<Integer,String> m2=new HashMap<Integer,String>();
          m2.put(855212, "Surya");//employee Id
          m2.put(904464, "Sai");
          m2.put(705456, "Saran");
          m2.put(863556, "Karuppu");
                   
          Set<Integer> s1=m2.keySet();
          
          Collection <String>s2=m2.values();
          
          Set<Entry<Integer, String>> s3=m2.entrySet();

          System.out.println("Iterating using keys using Keyset:");
          for( Integer i1 : m2.keySet())
          {
        	  System.out.println(i1);
          }
          System.out.println("Iterating using values using value:");
          for( String i2 : m2.values() )
          {
        	  System.out.println(i2);
          }
          System.out.println("Iterating using Pair Of valuse using Entryset:");
          for( Entry<Integer,String> i3 : m2.entrySet())
          {
        	  System.out.println(i3);
          }
          
       Iterator<Entry<Integer,String>>i1=s3.iterator();
       System.out.println("Iterating using Pair Of valuse using Iterator:");

       while(i1.hasNext())
       {
    	   System.out.println(i1.next());
       }
  	}

}
