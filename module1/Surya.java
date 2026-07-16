package module1;

public class Surya 

{
	Surya(char a, int b)
	{
		
		System.out.println("Constructo 2");
	
	}
	
	Surya()
	
	{
		this('Z', 60);
		System.out.println("Constructo 1");
	}
	
	
	public static void main(String[] args) 
	{
		new Surya();
		
	}
   
}
