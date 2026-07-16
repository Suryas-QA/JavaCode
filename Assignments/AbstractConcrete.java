package Assignments;
abstract class Animal
{
	abstract void sound();
	
		void eat()
		{
			System.out.println("Animal is eating");
		}
	}
class Dog extends Animal
{
	void sound()
	{
	System.out.println("Dog barks"); 

	}
}
public class AbstractConcrete 

{
  public static void main(String[] args) 
  {
	  Dog D1=new Dog();
	  D1.eat();
	  D1.sound();
	
}
}
