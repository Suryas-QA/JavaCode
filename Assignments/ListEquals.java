package Assignments;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListEquals 
{
	public static void main(String[] args) {
		
	
	List<String>list=new ArrayList<>();
    list.add("a");
    list.add("b");
    list.add("c");
    
    Iterator<String>i1=list.iterator();
    while (i1.hasNext())
    {
    	if(i1.next().equals("b")) {
    		i1.remove();
    	}
    }
    System.out.println(list);
}
}