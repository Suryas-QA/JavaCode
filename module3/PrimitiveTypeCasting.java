package module3;

public class PrimitiveTypeCasting 
{
	public static void main(String[] args) 
	{
		
		//int to double-widening
		int a =100;
		double d1=a;// implicitly
		
		System.out.println(d1);
		
		double d2=(double)a; //explicitly	
		System.out.println(d2);
		
		//double into int 
		double d=100.1;
		int il=(int)d;
		System.out.println(il);

	}

}
