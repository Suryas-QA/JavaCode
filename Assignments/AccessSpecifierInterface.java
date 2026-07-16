package Assignments;
public class AccessSpecifierInterface 
{
interface Animal
{
	String name="Surya";
	int a=100;
    void sound();//public can access at anywhere and default value can access within the class
    void eat();// public static final and interface values are public in nature
}
static class Dog implements Animal
{
	public void sound() 
	{
		System.out.println("Dog Says: Woof");
	}
	public void eat() 
	{
		System.out.println("Dog eats: Bones");
    }

public static void main(String[] args) 
{
  Dog d1=new Dog();
  System.out.println(Animal.name);
  System.out.println(Animal.a);
  
  d1.eat();
  d1.sound();

}
}
}