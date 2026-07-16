package Assignments;

public class SBufferInReDelete 
{
	public static void main(String[] args) 
	{
		StringBuffer s1=new StringBuffer ("Hello Java");
		
		System.out.println(s1);
		
		s1.insert(5, " Automation ");
		System.out.println(s1);
		
		s1.delete(0,5);
		System.out.println(s1);
		
		StringBuffer s2=new StringBuffer ("Hi Surya");
        s2.replace(0, 2, "Hello");		
		System.out.println(s2);
		
		s2.reverse();
		System.out.println(s2);
		
	}

}
