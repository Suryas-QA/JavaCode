package AssignmentsPart2;

public class PrimitiveDataBytetoInt 
{
	public static void main(String[] args) 
	{
		int i1=100;
		double doubleVal=i1;
		
		double d=99.99;
		int i2=(int)d;
		
		System.out.println("Widening");
		System.out.println(i1);
		System.out.println(doubleVal);
		
		System.out.println("Narrowing");
		System.out.println(d);
		System.out.println(i2);


		
	}

}
