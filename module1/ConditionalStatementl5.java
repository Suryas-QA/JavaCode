package module1;
public class ConditionalStatementl5
{
	public static void main(String[] args) 
	{
		int a=10;
		int b=20;
		int c=30;
		if(a<b)//true  for one partner is last else 
		{
			System.out.println(" Line 1");

			if(b>c)//false
				
			{
				System.out.println(" Line 2");
			}
			else
			{
				System.out.println("Line 3");
				
				if(b<=c)//true
				{
					System.out.println("Line 4");
					
				}
				else
				{
					
				}
			}
				
		}
	
		else
		{
			  System.out.println("Line 5");// any conditional statement can be written here

		}
	}
}
		