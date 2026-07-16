package Assignments;
interface A
{
	 void method1();
}
interface B extends A
{
}
public class DiamondProblem implements A,B
{

	public void method1() 
	{
		System.out.println("Diamond problem resolved");
	}
	public static void main(String[] args) 
	{
		
		DiamondProblem d1=new DiamondProblem();
		d1.method1();
	}

	
	

}
