package Assignments;
interface vehicle
{
	void start();
}
interface Fourwheeler extends vehicle
{
	void start2();
}
class car implements Fourwheeler
{
	public void start()
	{
		System.out.println("Car has 4 wheel");
	}
	public void start2()
	{
		System.out.println("Car Horn sound: Beep Beep");
	}
}
public class TwoInterfaceRelation
{
	public static void main(String[] args) 
	{
		Fourwheeler v1=new car();
		v1.start();
		v1.start2();
		
		
		
	}

}
