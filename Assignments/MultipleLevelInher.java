package Assignments;
interface S1
{
	void parent();
}
interface S2 extends S1
{
	void parent2();
}
public class MultipleLevelInher implements S1, S2 // multiple level inheritance
{

	public void parent2() 
	{
		System.out.println("S1 Inherited");
	}

	public void parent() 
	{
		System.out.println("S2 Inherited");
}

	public static void main(String[] args) 
	{
		MultipleLevelInher m1=new MultipleLevelInher();
		m1.parent();
		m1.parent2();
	}
}
