package Assignments;
public class constructor 
{
class A
{
	A(){
		System.out.println("shri");
	}
	
}
class B extends A
{
	B(){
		System.out.println("Hello");
	}
}
class C extends B
{
	C(){
		System.out.println("hi");
	}

	public static void main(String[] args) {
		new C();
	}
}
}

