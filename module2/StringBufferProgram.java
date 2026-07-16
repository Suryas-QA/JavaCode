package module2;

public class StringBufferProgram 
{
	public static void main(String[] args) 
	{
	StringBuffer s1=new StringBuffer("Automation"); // append will do combine for both sentence
	s1.append(" Testing");// mutable and it can be change
	System.out.println(s1); 
	s1.insert(18, " QA");
	System.out.println(s1);
	
	StringBuilder s2=new StringBuilder("API");// builder is also mutable and it can be changed
	s2.append(" Testing");
	
	System.out.println(s2);
	
	s2.delete(0, 4);
	System.out.println(s2);
	
	}
}
