package AssignmentsPart2;

public class PrimitiveDataWideNarrowing 
{
	public static void main(String[] args) 
	{
		byte b=30;
		int i1=b;
		
		System.out.println("Widening");
		System.out.println(b);
		System.out.println(i1);
		
		long l=130l;
		byte b2=(byte)l;
		System.out.println("Narrowing");
		System.out.println(l);
		System.out.println(b2);


		
	}

}
