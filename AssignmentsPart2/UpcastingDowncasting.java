package AssignmentsPart2;
class Animal
{
	void sound()
	{
		System.out.println("Animal make a sound");
	}
}
class Dog extends Animal
{
	void sound()
	{
		System.out.println("Dog barks");
	}
}
public class UpcastingDowncasting 
{
	public static void main(String[] args) 
	{
		System.out.println("Upcasting");
		Animal a =new Dog();
		a.sound();
		
		System.out.println("Downcasting");
		Dog d=(Dog) a;
		d.sound();
	}

}
