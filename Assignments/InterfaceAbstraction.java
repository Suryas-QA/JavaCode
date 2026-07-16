package Assignments;
interface Engine
{
	void start();
}
abstract class Vehicle
{
	public abstract void drive();
	
		void fuel()
		{
		System.out.println("Vehicle is refueling");
	}
	
}
class Car extends Vehicle implements Engine
{
	public void start() 
	{
		System.out.println("Car started");
	}
	public void drive() 
	{
	 System.out.println("Car is running");	
	}
	
}
public class InterfaceAbstraction 
{
	public static void main(String[] args) 
	{
		Engine e1=new Car();
		e1.start();
		
		Vehicle v1=new Car();
		v1.fuel();
		v1.drive();
		
	}

}
