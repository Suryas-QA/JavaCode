package module1;

public class FlipkartScenerio 
{
	public static void main() 
	{
		System.out.println("Static Method 1");
	}
	public  void main(int a) 
	{
		System.out.println("Static Method 2");

	}
	public  void main(double a) 
	{
		System.out.println("Static Method 3");

	}
	public static void main(String[] args) 
	{
		FlipkartScenerio f1=new FlipkartScenerio();
		f1.main(3.14);
		f1.main(96);
		main();
		
	}
}
