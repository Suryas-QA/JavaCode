package Practice;

public class StringBufferProgram 
{
	public static void main(String[] args) 
	{
		StringBufferProgram1 ssk=new StringBufferProgram1("Surya");
		ssk.append(" Saran");
		
		System.out.println(ssk);
		
		ssk.delete(0, 5);
		System.out.println(ssk);
		
		ssk.reverse();
		System.out.println(ssk);
	}

}
