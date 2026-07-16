package Assignments;

public class Flipkart 
{
	Flipkart ()
	{
		System.out.println("Statement 1"); 
		
	}
	public static void main(String[] args) 
	
	{
		Flipkart f1=new Flipkart();
		
		 System.out.println("GlobalNumber:" + LocalGlobal.globalNumber); 
		 System.out.println("Globalname:" + LocalGlobal.globalname); 

	} //this how we can access the static global variable on different class
	 
	

}
