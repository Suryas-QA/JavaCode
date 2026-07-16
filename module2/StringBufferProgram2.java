package module2;

public class StringBufferProgram2 
{
	public static void main(String[] args) 
	{
	StringBuffer s1=new StringBuffer("API Automation");
	
	s1.replace(0, 3, "Selenium");
	System.out.println(s1);
	s1.delete(0, 3);
	System.out.println(s1);
	s1.reverse();
	System.out.println(s1);
	
	StringBuilder s2=new StringBuilder("Manual");
	s2.reverse();
	System.out.println(s2);
	
	StringBuilder s3=new StringBuilder("Manual");
	s3.replace(0, 3, "Selenium");
	System.out.println(s3);

	}
}
