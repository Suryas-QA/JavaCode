package module3;

import java.util.HashMap;
import java.util.Map;

public class MapInterface 
{
	public static void main(String[] args) 
	{
          Map<Integer,String> m1=new HashMap<Integer,String>();
          m1.put(85, "Maths");
          m1.put(90, "English");
          m1.put(70, "Science");
          m1.put(86, "Tamil");
        
          System.out.println(m1);
          
          Map<Integer,String> m2=new HashMap<Integer,String>();
          m2.put(855212, "Surya");//employe Id
          m2.put(904464, "Sai");
          m2.put(705456, "Saran");
          m2.put(863556, "Karuppu");
          
          m2.putAll(m1);
          System.out.println(m2);
          
         boolean b1= m1.isEmpty();
         System.out.println(b1);
          
         boolean b2=m1.containsKey(90);
         System.out.println(b2);
         
         boolean b3=m1.containsValue("Sanskrit");
         System.out.println(b3);
         
        m1.remove(85);
        System.out.println(m1);
        
        m1.remove(70, "Science");
        System.out.println(m1);
        
        boolean b4= m1.equals(m2);
        System.out.println(b4);
        
        System.out.println(m1.get(85));
        
        Map<Integer,String> m3=new HashMap<Integer,String>();
        m3.put(65412358, "Ari");
        m3.put(65461345, "Soori");
        m3.put(95634133, "Pari");
        m3.put(68762163, "Kari");
        
        System.out.println(m3);
        m3.replace(65412358, "Dolli");
        System.out.println(m3);
        
        m3.replace(95634133, "Pari", "Chellam");
        System.out.println(m3);

        System.out.println(m3.size());

  	
	}

}
