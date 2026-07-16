package module2;

import java.util.Arrays;

public class StringAnagram 
{
        public static void main(String[] args) 
        {
                String s1="nest";
                String s2="sent";
                
        if(s1.length()!=s2.length())
        {
                System.out.println("They can never be anagram");
        }
        else
        {
                char c1[]=s1.toCharArray();
                char c2[]=s2.toCharArray();
                System.out.println("After converting String into Array:");
                System.out.println(Arrays.toString(c1));
                System.out.println(Arrays.toString(c2));

                Arrays.sort(c1);
                Arrays.sort(c2);
                System.out.println("After Sorting:");

                System.out.println(Arrays.toString(c1));
                System.out.println(Arrays.toString(c2));
                
                if(Arrays.equals(c1, c2))
                {
                        System.out.println("They are anagram");
                }
                else
                {
                        System.out.println("They are NOT anagram");
                }
                
                
        }
                
                
        }
}