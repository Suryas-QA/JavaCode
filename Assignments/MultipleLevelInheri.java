package Assignments;
interface Z1
{
	void method1();
}
interface Z2 extends Z1

{
	  void method2();
}

public class MultipleLevelInheri implements Z2
{
	public static void main(String[] args) 
	{
		MultipleLevelInheri m1=new MultipleLevelInheri();
		m1.method1();
		m1.method2();
	}

	public void method1() {
		System.out.println("Z1 inherted");
	}

	public void method2() {
		System.out.println("Z2 inhertied");

	}

}
