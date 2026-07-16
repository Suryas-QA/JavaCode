package Assignments;
class animal
{
	void sound()
	{
		System.out.println("Animals make a sound");
	}
}
class dog extends animal
{
	void sound()
	{
		System.out.println("Dog barkes"); 
	}
	
}
public class Methodoverriding 
{
 public static void main(String[] args) 
 {
	 
animal a1= new dog();
a1.sound();
}
}
