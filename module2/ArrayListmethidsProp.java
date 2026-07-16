package module2;

import java.util.ArrayList;

public class ArrayListmethidsProp 
{
        public static void main(String[] args) 
        {
                ArrayList a1=new ArrayList();
                a1.add(90);
                a1.add("Ram");
                a1.add(90.6);
                a1.add(179);
                a1.add('M');
                a1.add("IND");
                System.out.println(a1);


                for(int i=0;i<a1.size();i++)
                {
                System.out.println(a1.get(i));
                }
                
                for(int i=0;i<a1.size();i++)
                {
                	System.out.println(a1.get(i));
                }
        }
}
