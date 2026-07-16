package module2;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListmethodsProp2 
{
        public static void main(String[] args) 
        {
                ArrayList<Integer> a1=new ArrayList<Integer>();
                a1.add(80);
                a1.add(270);
                a1.add(900);
                a1.add(460);
                a1.add(560);
                System.out.println(a1);
                
                
                Collections.sort(a1);
                System.out.println("After Sorting ->"+a1);
                
                Collections .reverse(a1);
                System.out.println("After Sorting reverse ->"+a1);
                
                System.out.println(Collections.max(a1));
                System.out.println(        Collections.min(a1));
                Collections.replaceAll(a1, 270, 320);
                System.out.println(a1);
                        /*indexing-true
                         * order of insertion-true
                         * 
                         * 
                         */
                
                ArrayList<Integer> a2=new ArrayList<Integer>();
                a2.add(100);
                a2.add(700);
                a2.add(300);
                a2.add(1, 1000);
                System.out.println(a2);
                
                a2.addAll(a1);
               System.out.println(a2);
                
                a2.addAll(0, a1);
                System.out.println(a2);
                
              a2.removeAll(a1);
                
              System.out.println("Removing entire A1->"+a2);
                
        }
}