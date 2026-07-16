package Assignments;

public class LocalGlobal 

{
	static int globalNumber=200;
	static String globalname="Surya";
	
	public static void main(String[] args) 
	
	{
	 int localVariable=100;
	 String localname="Ram";
	 localVariable=50; // This is how we have to update the local variable
	 
	 
	 System.out.println("---Global variable---");
	 System.out.println("GlobalNumber:" + globalNumber); 
	 System.out.println("Globalname" + globalname); 

	 System.out.println("---Local Variable---");
	 System.out.println("LocalVariable:" + localVariable);
	 System.out.println("Localname:" + localname); 
		


	}

}
