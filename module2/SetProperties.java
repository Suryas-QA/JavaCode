package module2;

import java.util.HashSet;
import java.util.Set;

public class SetProperties 
{
	public static void main(String[] args) 
	{
          Set <String>s1=new HashSet<String>();	
          s1.add("Susa");
          s1.add("Ram");
          s1.add("Surya");
          s1.add("Ram");
          s1.add("Saran");
          
          System.out.println(s1);// it will not follow indexing and random details will be added on the line

	}

}
