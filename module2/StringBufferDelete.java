package module2;

public class StringBufferDelete 
{
	public static void main(String[] args) 
	{
		StringBuffer s1=new StringBuffer("API testing");
		
		s1.insert(3, " Rest Assured ");
		System.out.println(s1);
		s1.delete(0, 4);
				System.out.println(s1);
	} 
	

}
