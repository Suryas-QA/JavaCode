package Assignments;

public class SimpleConstructor {
SimpleConstructor()
{
	System.out.println("3");
}
SimpleConstructor(int x)
{
	this();
	System.out.println("4");
}
public static void main(String[] args) {
	new SimpleConstructor(5);
	
}
}
